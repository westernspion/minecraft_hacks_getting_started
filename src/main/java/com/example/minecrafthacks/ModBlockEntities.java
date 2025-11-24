package com.example.minecrafthacks;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<TurretBlockEntity> TURRET_BLOCK_ENTITY;

    static {
        MinecraftHacks.LOGGER.info("[Peashooter] Starting TURRET_BLOCK_ENTITY registration");
        try {
            TURRET_BLOCK_ENTITY = Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    Identifier.of(MinecraftHacks.MOD_ID, "turret_block_entity"),
                    BlockEntityType.Builder.create(TurretBlockEntity::new, ModBlocks.TURRET_BLOCK).build(null)
            );
            MinecraftHacks.LOGGER.info("[Peashooter] TURRET_BLOCK_ENTITY registered successfully");
        } catch (Exception e) {
            MinecraftHacks.LOGGER.error("[Peashooter] Error registering TURRET_BLOCK_ENTITY", e);
            throw e;
        }
    }

    public static void registerBlockEntities() {
        MinecraftHacks.LOGGER.info("Registering Mod Block Entities for " + MinecraftHacks.MOD_ID);
    }
}
