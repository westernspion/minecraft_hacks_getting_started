package com.example.minecrafthacks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;

public class TurretBlock extends BlockWithEntity {
    public static final MapCodec<TurretBlock> CODEC = createCodec(TurretBlock::new);
    private static final VoxelShape SHAPE = Block.createCuboidShape(2.0, 0.0, 2.0, 14.0, 14.0, 14.0);

    public TurretBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos belowPos = pos.down();
        BlockState belowState = world.getBlockState(belowPos);
        // Only allow placement on grass or dirt blocks
        return belowState.isIn(net.minecraft.registry.tag.BlockTags.DIRT) ||
               belowState.isOf(Blocks.GRASS_BLOCK);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, net.minecraft.util.math.Direction direction, BlockState neighborState, net.minecraft.world.WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        // Break if ground is removed
        if (direction == net.minecraft.util.math.Direction.DOWN && !this.canPlaceAt(state, world, pos)) {
            return Blocks.AIR.getDefaultState();
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        MinecraftHacks.LOGGER.info("[Peashooter] TurretBlock.createBlockEntity called at {}", pos);
        try {
            TurretBlockEntity entity = new TurretBlockEntity(pos, state);
            MinecraftHacks.LOGGER.info("[Peashooter] TurretBlockEntity created successfully");
            return entity;
        } catch (Exception e) {
            MinecraftHacks.LOGGER.error("[Peashooter] Error creating TurretBlockEntity", e);
            throw e;
        }
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return world.isClient ? null : validateTicker(type, ModBlockEntities.TURRET_BLOCK_ENTITY, TurretBlockEntity::tick);
    }
}
