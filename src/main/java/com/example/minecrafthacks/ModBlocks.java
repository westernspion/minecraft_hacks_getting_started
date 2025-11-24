package com.example.minecrafthacks;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    // Create the peashooter block (looks like green slime, plant-like)
    public static final Block TURRET_BLOCK = registerBlock("turret_block",
            new TurretBlock(AbstractBlock.Settings.create()
                    .strength(0.5f) // Easy to break like a plant
                    .sounds(BlockSoundGroup.SLIME)
                    .nonOpaque()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(MinecraftHacks.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(MinecraftHacks.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        MinecraftHacks.LOGGER.info("Registering Mod Blocks for " + MinecraftHacks.MOD_ID);

        // Add peashooter to the Functional Blocks creative tab
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(TURRET_BLOCK);
        });
    }
}
