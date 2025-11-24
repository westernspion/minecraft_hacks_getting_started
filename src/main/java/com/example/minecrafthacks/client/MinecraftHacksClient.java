package com.example.minecrafthacks.client;

import com.example.minecrafthacks.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class MinecraftHacksClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Register the renderer for PeaEntity - uses the slime ball item renderer
        EntityRendererRegistry.register(ModEntities.PEA_ENTITY, FlyingItemEntityRenderer::new);
    }
}
