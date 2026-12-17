package de.airstrike;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class AirstrikeMod implements ModInitializer {
    public static final String MOD_ID = "airstrike";

    public static final Item SMALL_AIRSTRIKE = register("small_airstrike");
    public static final Item MEDIUM_AIRSTRIKE = register("medium_airstrike");
    public static final Item LARGE_AIRSTRIKE = register("large_airstrike");
    public static final Item ATOMIC_BOMB = register("atomic_bomb");
    public static final Item BOMBER_PLANE = Registry.register(
        Registries.ITEM, Identifier.of(MOD_ID, "bomber_plane"),
        new Item(new Item.Settings().maxCount(1))
    );

    private static Item register(String name) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name),
            new AirstrikeItem(new Item.Settings().maxCount(1), name.equals("small_airstrike") ? 3.5F :
                name.equals("medium_airstrike") ? 5.5F :
                name.equals("large_airstrike") ? 7.5F : 16.0F,
                name.equals("atomic_bomb")));
    }

    @Override
    public void onInitialize() {
        AirstrikeScheduler.initialize();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(SMALL_AIRSTRIKE);
            entries.add(MEDIUM_AIRSTRIKE);
            entries.add(LARGE_AIRSTRIKE);
            entries.add(ATOMIC_BOMB);
        });
    }
}
