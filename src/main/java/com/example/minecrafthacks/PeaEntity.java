package com.example.minecrafthacks;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class PeaEntity extends ThrownItemEntity {
    public PeaEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
        super(entityType, world);
    }

    public PeaEntity(World world, LivingEntity owner) {
        super(ModEntities.PEA_ENTITY, world);
        this.setOwner(owner);
        this.setPosition(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
    }

    public PeaEntity(World world, double x, double y, double z) {
        super(ModEntities.PEA_ENTITY, world);
        this.setPosition(x, y, z);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.SLIME_BALL; // Green-ish item for particles
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);

        if (!this.getWorld().isClient) {
            MinecraftHacks.LOGGER.info("[Pea] Hit entity: {}", entityHitResult.getEntity().getName().getString());

            // Deal damage to target
            if (entityHitResult.getEntity() instanceof LivingEntity target) {
                boolean damaged = target.damage(this.getDamageSources().thrown(this, this.getOwner()), 10.0F);
                MinecraftHacks.LOGGER.info("[Pea] Damage applied: {}, target health: {}", damaged, target.getHealth());
            }

            // Spawn particles
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);

        if (!this.getWorld().isClient && hitResult.getType() == HitResult.Type.BLOCK) {
            // Only handle block collisions here (entity hits are handled in onEntityHit)
            MinecraftHacks.LOGGER.info("[Pea] Hit block at {}", hitResult.getPos());
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 3) {
            // Green particle effect
            for (int i = 0; i < 8; i++) {
                this.getWorld().addParticle(
                    new ItemStackParticleEffect(ParticleTypes.ITEM, this.getStack()),
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    0.0,
                    0.0,
                    0.0
                );
            }
        }
    }
}
