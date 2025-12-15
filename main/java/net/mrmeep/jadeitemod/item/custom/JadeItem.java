package net.mrmeep.jadeitemod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.mrmeep.jadeitemod.block.ModBlocks;
import net.mrmeep.jadeitemod.block.custom.JadeItemBlock;

public class JadeItem extends Item {
    public JadeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        Player player = context.getPlayer();

        if (!level.isClientSide) {
            BlockState current = level.getBlockState(pos);

            if (current.getBlock() == ModBlocks.JADE_ITEM_BLOCK.get()) {
                int count = current.getValue(JadeItemBlock.COUNT);
                if (count < 4) {
                    level.setBlock(pos, current.setValue(JadeItemBlock.COUNT, count + 1), 3);
                    if (player != null && !player.isCreative()) {
                        context.getItemInHand().shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                } else {
                    return InteractionResult.PASS;
                }
            }

            if (level.getBlockState(pos).canBeReplaced()) {
                BlockState toPlace = ModBlocks.JADE_ITEM_BLOCK.get().defaultBlockState().setValue(JadeItemBlock.COUNT, 1);
                level.setBlock(pos, toPlace, 3);
                if (player != null && !player.isCreative()) {
                    context.getItemInHand().shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }
}