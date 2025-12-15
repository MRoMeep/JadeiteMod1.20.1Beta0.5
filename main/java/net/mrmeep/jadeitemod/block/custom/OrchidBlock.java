package net.mrmeep.jadeitemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.mrmeep.jadeitemod.block.ModBlocks;
import net.mrmeep.jadeitemod.item.ModItems;
import net.minecraft.core.Direction;


import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class OrchidBlock extends HorizontalDirectionalBlock implements BonemealableBlock {
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 2);

    public static final VoxelShape SHAPE_NORTH = Block.box(0, 0, 6, 16, 16, 16);
    public static final VoxelShape SHAPE_SOUTH = Block.box(0, 0, 0, 16, 16, 10);
    public static final VoxelShape SHAPE_WEST  = Block.box(6, 0, 0, 16, 16, 16);
    public static final VoxelShape SHAPE_EAST  = Block.box(0, 0, 0, 10, 16, 16);

    private static final Map<BlockPos, Long> RECENT_PLAYER_DESTROY = new ConcurrentHashMap<>();
    private static final long PLAYER_DROP_TIMEOUT = 4L;


    public OrchidBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(AGE, 0));
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        if (age < 2) {

            if (random.nextInt(10) == 0) {
                BlockState next = state.setValue(AGE, age + 1);
                level.setBlock(pos, next, 3);

                level.playSound(null, pos, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
                level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5,
                        pos.getZ() + 0.5, 6, 0.2, 0.2, 0.2, 0.0);
            }
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, AGE);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction dir = state.getValue(FACING);
        BlockPos behind = pos.relative(dir.getOpposite());
        BlockState blockBehind = level.getBlockState(behind);
        return blockBehind.is(BlockTags.LOGS);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction dir = ctx.getClickedFace();
        if (dir.getAxis().isHorizontal()) {
            return this.defaultBlockState().setValue(FACING, dir);
        }
        return null;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Direction dir = state.getValue(FACING);
        return switch (dir) {
            case NORTH -> SHAPE_NORTH;
            case SOUTH -> SHAPE_SOUTH;
            case WEST  -> SHAPE_WEST;
            case EAST  -> SHAPE_EAST;
            default -> SHAPE_NORTH;
        };
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        return state.getValue(AGE) < 2;
    }

    @Override
    public boolean isBonemealSuccess(net.minecraft.world.level.Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        int currentAge = state.getValue(AGE);
        if (currentAge < 2) {
            BlockState next = state.setValue(AGE, currentAge + 1);
            level.setBlock(pos, next, 3);
            level.playSound(null, pos, SoundEvents.BONE_MEAL_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5,
                    pos.getZ() + 0.5, 10, 0.25, 0.25, 0.25, 0.0);
        }
    }

    @Override
    public void onPlace(BlockState state, net.minecraft.world.level.Level level, BlockPos pos,
                        BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);

        if (!level.isClientSide && !isMoving) {
            level.playSound(null, pos, SoundEvents.GRASS_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
    }


    @Override
    public void playerWillDestroy(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide) {
            RECENT_PLAYER_DESTROY.put(pos.immutable(), level.getGameTime());

            if (!player.isCreative()) {
                int age = state.getValue(AGE);
                int dropCount = (age < 2) ? 1 : (2 + level.random.nextInt(2));
                Block.popResource(level, pos, new ItemStack(ModItems.ORCHID.get(), dropCount));
            }

            level.playSound(null, pos, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        super.playerWillDestroy(level, pos, state, player);
    }



    @Override
    public void onRemove(BlockState oldState, net.minecraft.world.level.Level level, BlockPos pos,
                         BlockState newState, boolean isMoving) {
        if (!oldState.is(newState.getBlock())) {
            if (!level.isClientSide) {
                Long time = RECENT_PLAYER_DESTROY.get(pos);
                if (time != null) {
                    long delta = level.getGameTime() - time;
                    if (delta <= PLAYER_DROP_TIMEOUT) {
                        RECENT_PLAYER_DESTROY.remove(pos);
                        super.onRemove(oldState, level, pos, newState, isMoving);
                        return;
                    } else {
                        RECENT_PLAYER_DESTROY.remove(pos);
                    }
                }

                int age = oldState.getValue(AGE);
                int dropCount = (age < 2) ? 1 : (2 + level.random.nextInt(2));
                Block.popResource(level, pos, new ItemStack(ModItems.ORCHID.get(), dropCount));
            }
        }
        super.onRemove(oldState, level, pos, newState, isMoving);
    }

    @Override
    public void neighborChanged(BlockState state, net.minecraft.world.level.Level level,
                                BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        if (!canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }

        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
    }


    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack(ModItems.ORCHID.get());
    }
}
