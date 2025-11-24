package com.example.minecrafthacks;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SuperStickItem extends Item {
    public SuperStickItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // One-hit kill - deal massive damage
        if (!target.getWorld().isClient) {
            // Deal 1000 damage (way more than any mob's health)
            target.damage(target.getDamageSources().playerAttack((PlayerEntity) attacker), 1000.0F);
        }

        // Don't damage the item (unbreakable)
        return true;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        // Can add special abilities here if needed later
        return TypedActionResult.success(user.getStackInHand(hand));
    }
}
