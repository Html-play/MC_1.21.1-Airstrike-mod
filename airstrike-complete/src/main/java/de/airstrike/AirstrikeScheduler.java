package de.airstrike;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

public final class AirstrikeScheduler {
    private static final List<Strike> ACTIVE = new ArrayList<>();
    private static final DustParticleEffect RED_MARKER =
        new DustParticleEffect(new Vector3f(1.0F, 0.02F, 0.02F), 1.8F);

    private AirstrikeScheduler() {}

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Iterator<Strike> it = ACTIVE.iterator();
            while (it.hasNext()) {
                Strike strike = it.next();
                strike.ticksLeft--;

                // Red target ring and smoke signal while the countdown runs.
                if (strike.ticksLeft % 5 == 0) {
                    double r = strike.atomic ? 5.0 : 2.5;
                    for (int i = 0; i < 24; i++) {
                        double a = (Math.PI * 2.0 * i) / 24.0;
                        strike.world.spawnParticles(RED_MARKER,
                            strike.pos.x + Math.cos(a) * r, strike.pos.y + 0.15,
                            strike.pos.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
                    }
                    strike.world.spawnParticles(ParticleTypes.SMOKE,
                        strike.pos.x, strike.pos.y + 0.4, strike.pos.z,
                        5, 0.35, 0.1, 0.35, 0.01);
                }

                // Audible warning and countdown message once per second.
                if (strike.ticksLeft % 20 == 0 && strike.ticksLeft > 0) {
                    int seconds = strike.ticksLeft / 20;
                    strike.world.playSound(null, strike.pos.x, strike.pos.y, strike.pos.z,
                        SoundEvents.BLOCK_BELL_USE, SoundCategory.HOSTILE, 3.0F,
                        strike.atomic ? 0.45F : 0.8F);
                    for (ServerPlayerEntity player : strike.world.getPlayers()) {
                        if (player.squaredDistanceTo(strike.pos) < 1600) {
                            player.sendMessage(Text.literal(
                                (strike.atomic ? "☢ ATOMWARNUNG: " : "LUFTSCHLAG: ") +
                                seconds + " Sekunden!"), true);
                        }
                    }
                }

                if (strike.ticksLeft <= 0) {
                    // Flyover smoke trail and impact burst.
                    strike.world.spawnParticles(ParticleTypes.LARGE_SMOKE,
                        strike.pos.x, strike.pos.y + 1, strike.pos.z,
                        strike.atomic ? 120 : 45, 2.5, 1.2, 2.5, 0.08);
                    strike.world.spawnParticles(ParticleTypes.EXPLOSION,
                        strike.pos.x, strike.pos.y + 1, strike.pos.z, 1, 0, 0, 0, 0);

                    strike.world.createExplosion(null, strike.pos.x, strike.pos.y,
                        strike.pos.z, strike.power, World.ExplosionSourceType.TNT);

                    if (strike.atomic) {
                        strike.world.spawnParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                            strike.pos.x, strike.pos.y + 2, strike.pos.z,
                            180, 5.0, 3.0, 5.0, 0.04);
                    }
                    if (strike.plane != null && strike.plane.isAlive()) strike.plane.discard();
                    it.remove();
                }
            }
        });
    }

    public static void schedule(ServerWorld world, Vec3d pos, float power, boolean atomic) {
        // A paper-item entity uses the custom bomber-plane sprite and visibly crosses the target.
        Vec3d start = pos.add(-28.0, 18.0, -4.0);
        ItemEntity plane = new ItemEntity(world, start.x, start.y, start.z,
            new ItemStack(AirstrikeMod.BOMBER_PLANE));
        plane.setNoGravity(true);
        plane.setVelocity(0.72, -0.02, 0.10);
        plane.setPickupDelay(32767);
        world.spawnEntity(plane);

        Strike strike = new Strike(world, pos, power, atomic, plane, 100);
        ACTIVE.add(strike);

        world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.BLOCK_BELL_USE,
            SoundCategory.HOSTILE, atomic ? 5.0F : 3.0F, atomic ? 0.35F : 0.65F);
        for (ServerPlayerEntity player : world.getPlayers()) {
            if (player.squaredDistanceTo(pos) < 1600) {
                player.sendMessage(Text.literal(atomic
                    ? "☢ ATOMWARNUNG! Bomber im Anflug – Einschlag in 5 Sekunden!"
                    : "LUFTSCHLAG! Ziel markiert – Einschlag in 5 Sekunden!"), false);
            }
        }
    }

    private static final class Strike {
        final ServerWorld world;
        final Vec3d pos;
        final float power;
        final boolean atomic;
        final ItemEntity plane;
        int ticksLeft;

        Strike(ServerWorld world, Vec3d pos, float power, boolean atomic,
               ItemEntity plane, int ticksLeft) {
            this.world = world;
            this.pos = pos;
            this.power = power;
            this.atomic = atomic;
            this.plane = plane;
            this.ticksLeft = ticksLeft;
        }
    }
}
