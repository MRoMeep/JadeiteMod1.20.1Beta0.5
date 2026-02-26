package net.mrmeep.jadeitemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.mrmeep.jadeitemod.block.entity.StandBlockEntity;
import org.jetbrains.annotations.Nullable;

public class Stand extends BaseEntityBlock {
    public Stand(Properties properties) {
        super(properties);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StandBlockEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof StandBlockEntity standBE) {
                ItemStack itemInHand = player.getItemInHand(hand);
                ItemStack itemInSlot = standBE.getItem();

                if (itemInSlot.isEmpty() && !itemInHand.isEmpty()) {
                    standBE.setItem(itemInHand.split(1));
                    return InteractionResult.SUCCESS;
                } else if (!itemInSlot.isEmpty()) {
                    player.getInventory().add(standBE.removeItem());
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof StandBlockEntity standBE) {
                standBE.dropContent();
            }
            super.onRemove(state, level, pos, newState, isMoving);
        }
    }
}