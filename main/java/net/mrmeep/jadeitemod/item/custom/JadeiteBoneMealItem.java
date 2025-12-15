package net.mrmeep.jadeitemod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.mrmeep.jadeitemod.advancement.ModCriteriaTriggers;
import net.mrmeep.jadeitemod.block.ModBlocks;

public class JadeiteBoneMealItem extends Item {

    public JadeiteBoneMealItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        BlockState targetState = level.getBlockState(pos);

        if (targetState.is(Blocks.FARMLAND)) {
            IntegerProperty moisture = (IntegerProperty) targetState.getBlock().getStateDefinition().getProperty("moisture");
            int currentMoisture = targetState.getValue(moisture);

            BlockState newState = ModBlocks.JADEITE_FARMLAND.get().defaultBlockState().setValue(moisture, currentMoisture);

            if (!level.isClientSide) {
                level.setBlock(pos, newState, 3);

                level.playSound(null, pos, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS, 1.0f, 1.0f);

                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles((ParticleOptions) ParticleTypes.HAPPY_VILLAGER,
                            pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                            10, 0.25, 0.25, 0.25, 0.0);
                }

                if (player != null && !player.isCreative()) {
                    stack.shrink(1);
                }
                if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
                    ModCriteriaTriggers.UPGRADE_FARMLAND.trigger(serverPlayer);
                }

            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }
}
