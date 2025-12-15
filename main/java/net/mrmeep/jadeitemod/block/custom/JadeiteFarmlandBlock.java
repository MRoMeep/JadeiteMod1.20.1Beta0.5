package net.mrmeep.jadeitemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.RandomSource;
import net.minecraftforge.common.IPlantable;
import net.mrmeep.jadeitemod.block.ModBlocks;
import net.mrmeep.jadeitemod.item.ModItems;

public class JadeiteFarmlandBlock extends FarmBlock {

    private static final int GROWTH_MULTIPLIER = 5; // grows faster

    public JadeiteFarmlandBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, net.minecraft.core.Direction direction, IPlantable plantable) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        BlockPos above = pos.above();
        BlockState aboveState = level.getBlockState(above);
        Block blockAbove = aboveState.getBlock();

        if (blockAbove instanceof CropBlock crop) {
            for (int i = 0; i < GROWTH_MULTIPLIER - 1; i++) {
                crop.randomTick(aboveState, level, above, random);
            }
        }
    }

    @Override
    public void onRemove(BlockState oldState, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        super.onRemove(oldState, level, pos, newState, isMoving);
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, net.minecraft.world.entity.player.Player player) {
        if (!level.isClientSide) {
            if (!player.isCreative()) {
                Block.popResource(level, pos, new ItemStack(ModBlocks.JADEITE_FARMLAND.get()));
            }
        }
        super.playerWillDestroy(level, pos, state, player);
    }


}
