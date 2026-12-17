package de.airstrike;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class AirstrikeItem extends Item {
    private final float power;
    private final boolean atomic;

    public AirstrikeItem(Settings settings, float power, boolean atomic) {
        super(settings);
        this.power = power;
        this.atomic = atomic;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        HitResult hit = user.raycast(128.0D, 1.0F, false);

        if (hit.getType() != HitResult.Type.BLOCK) {
            return TypedActionResult.fail(stack);
        }

        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            BlockHitResult blockHit = (BlockHitResult) hit;
            AirstrikeScheduler.schedule(serverWorld, blockHit.getBlockPos().toCenterPos(),
                power, atomic);
            if (!user.getAbilities().creativeMode) stack.decrement(1);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
