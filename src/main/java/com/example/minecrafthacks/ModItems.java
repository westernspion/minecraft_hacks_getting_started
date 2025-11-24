package com.example.minecrafthacks;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    // Create a custom "Super Stick" item - one hit kill!
    public static final Item SUPER_STICK = registerItem("super_stick",
            new SuperStickItem(new Item.Settings().maxDamage(0)));

    // Create Flo the horse spawn egg
    public static final Item FLO_SPAWN_EGG = registerItem("flo_spawn_egg",
            new FloHorseSpawnEgg(new Item.Settings().maxCount(16)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,
            Identifier.of(MinecraftHacks.MOD_ID, name), item);
    }

    public static void registerModItems() {
        MinecraftHacks.LOGGER.info("Registering Mod Items for " + MinecraftHacks.MOD_ID);

        // Add items to creative tabs so they're easy to find
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(SUPER_STICK);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.add(FLO_SPAWN_EGG);
        });
    }
}
