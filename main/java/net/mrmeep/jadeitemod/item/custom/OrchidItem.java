package net.mrmeep.jadeitemod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;
import net.mrmeep.jadeitemod.block.ModBlocks;

public class OrchidItem extends Item {
    public OrchidItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        Direction face = context.getClickedFace();
        BlockState clickedState = level.getBlockState(clickedPos);

        if (!clickedState.is(BlockTags.LOGS)) {
            return InteractionResult.FAIL;
        }

        if (!face.getAxis().isHorizontal()) {
            return InteractionResult.FAIL;
        }

        BlockPos placePos = clickedPos.relative(face);

        if (!level.getBlockState(placePos).canBeReplaced()) {
            return InteractionResult.FAIL;
        }

        BlockState orchidState = ModBlocks.ORCHID_BLOCK.get().defaultBlockState()
                .setValue(net.minecraft.world.level.block.HorizontalDirectionalBlock.FACING, face);

        level.setBlock(placePos, orchidState, 3);

        if (!context.getPlayer().isCreative()) {
            context.getItemInHand().shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}
