package com.example.minecrafthacks;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class FloHorseSpawnEgg extends Item {
    public FloHorseSpawnEgg(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();

        if (world.isClient) {
            return ActionResult.SUCCESS;
        }

        BlockPos pos = context.getBlockPos();
        Direction facing = context.getSide();
        BlockPos spawnPos = pos.offset(facing);

        // Spawn the horse
        HorseEntity flo = EntityType.HORSE.create(world);
        if (flo != null) {
            // Position the horse
            flo.refreshPositionAndAngles(
                spawnPos.getX() + 0.5,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5,
                0.0F,
                0.0F
            );

            // Make Flo already tamed and saddled
            flo.setTame(true);
            flo.setOwnerUuid(context.getPlayer() != null ? context.getPlayer().getUuid() : null);

            // Add a saddle to Flo's inventory
            ItemStack saddle = new ItemStack(Items.SADDLE);
            flo.equipStack(net.minecraft.entity.EquipmentSlot.BODY, saddle);

            // Set custom name
            flo.setCustomName(net.minecraft.text.Text.literal("Flo"));
            flo.setCustomNameVisible(true);

            // Boost stats to make Flo special - she's faster, jumps higher, and has more health
            var healthAttr = flo.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_MAX_HEALTH);
            if (healthAttr != null) healthAttr.setBaseValue(30.0);

            var speedAttr = flo.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_MOVEMENT_SPEED);
            if (speedAttr != null) speedAttr.setBaseValue(0.35);

            var jumpAttr = flo.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_JUMP_STRENGTH);
            if (jumpAttr != null) jumpAttr.setBaseValue(1.2);

            flo.setHealth(30.0F);

            // Spawn in the world
            world.spawnEntity(flo);

            // Use up one spawn egg
            PlayerEntity player = context.getPlayer();
            if (player != null && !player.getAbilities().creativeMode) {
                context.getStack().decrement(1);
            }
        }

        return ActionResult.CONSUME;
    }
}
