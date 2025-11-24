package com.example.minecrafthacks;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<PeaEntity> PEA_ENTITY = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(MinecraftHacks.MOD_ID, "pea"),
            EntityType.Builder.<PeaEntity>create(PeaEntity::new, SpawnGroup.MISC)
                    .dimensions(0.25f, 0.25f)
                    .maxTrackingRange(4)
                    .trackingTickInterval(10)
                    .build(null)
    );

    public static void registerModEntities() {
        MinecraftHacks.LOGGER.info("Registering Mod Entities for " + MinecraftHacks.MOD_ID);
    }
}
