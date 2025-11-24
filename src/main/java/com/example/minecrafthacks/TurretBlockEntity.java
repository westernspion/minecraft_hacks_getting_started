package com.example.minecrafthacks;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class TurretBlockEntity extends BlockEntity {
    private static final int SCAN_RADIUS = 16; // How far the peashooter can see
    private static final int SHOOT_COOLDOWN = 30; // Ticks between shots (1.5 seconds, like PvZ)
    private int cooldownTimer = 0;

    public TurretBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TURRET_BLOCK_ENTITY, pos, state);
        MinecraftHacks.LOGGER.info("[Peashooter] BlockEntity created at {}", pos);
    }

    public static void tick(World world, BlockPos pos, BlockState state, TurretBlockEntity turret) {
        if (world.isClient) return;

        // Decrease cooldown timer
        if (turret.cooldownTimer > 0) {
            turret.cooldownTimer--;
            return;
        }

        try {
            MinecraftHacks.LOGGER.info("[Peashooter] Tick starting at {}", pos);

            // Find the nearest hostile mob
            Box searchBox = new Box(pos).expand(SCAN_RADIUS);
            MinecraftHacks.LOGGER.info("[Peashooter] Searching for mobs in box: {}", searchBox);

            List<LivingEntity> hostileMobs = world.getEntitiesByClass(
                LivingEntity.class,
                searchBox,
                entity -> entity.isAlive() && entity instanceof Monster
            );

            MinecraftHacks.LOGGER.info("[Peashooter] Found {} hostile mobs", hostileMobs.size());

            if (hostileMobs.isEmpty()) {
                return;
            }

            // Get the closest mob
            LivingEntity target = null;
            double closestDistance = Double.MAX_VALUE;

            for (LivingEntity mob : hostileMobs) {
                double dx = mob.getX() - (pos.getX() + 0.5);
                double dy = mob.getY() - (pos.getY() + 0.5);
                double dz = mob.getZ() - (pos.getZ() + 0.5);
                double distance = dx * dx + dy * dy + dz * dz;

                if (distance < closestDistance) {
                    closestDistance = distance;
                    target = mob;
                }
            }

            if (target != null) {
                MinecraftHacks.LOGGER.info("[Peashooter] Shooting at target: {}", target.getName().getString());
                // Shoot a pea at the target
                shootPea(world, pos, target);
                turret.cooldownTimer = SHOOT_COOLDOWN;
            }
        } catch (Exception e) {
            MinecraftHacks.LOGGER.error("[Peashooter] Error during tick", e);
        }
    }

    private static void shootPea(World world, BlockPos pos, LivingEntity target) {
        try {
            MinecraftHacks.LOGGER.info("[Peashooter] Creating pea entity");

            // Spawn pea from TOP of the peashooter (above the block)
            double peaX = pos.getX() + 0.5;
            double peaY = pos.getY() + 1.2; // Above the block to avoid hitting it
            double peaZ = pos.getZ() + 0.5;

            PeaEntity pea = new PeaEntity(world, peaX, peaY, peaZ);

            MinecraftHacks.LOGGER.info("[Peashooter] Pea created at ({}, {}, {}), calculating trajectory", peaX, peaY, peaZ);

            // Calculate STRAIGHT trajectory (like PvZ) - no arc
            double deltaX = target.getX() - peaX;
            double deltaY = target.getBodyY(0.5) - peaY;
            double deltaZ = target.getZ() - peaZ;

            // Normalize to get direction, then scale for speed
            double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
            double speed = 1.5; // Fast and straight like PvZ

            MinecraftHacks.LOGGER.info("[Peashooter] Target at ({}, {}, {}), distance: {}",
                target.getX(), target.getBodyY(0.5), target.getZ(), distance);

            // Set velocity for straight horizontal shooting (perfectly accurate)
            pea.setVelocity(
                (deltaX / distance) * speed,
                (deltaY / distance) * speed, // Straight line, no arc
                (deltaZ / distance) * speed
            );

            MinecraftHacks.LOGGER.info("[Peashooter] Spawning pea entity in world");
            world.spawnEntity(pea);
            MinecraftHacks.LOGGER.info("[Peashooter] Pea spawned successfully!");

        } catch (Exception e) {
            MinecraftHacks.LOGGER.error("[Peashooter] Error shooting pea", e);
        }
    }
}
