package net.mrmeep.jadeitemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.mrmeep.jadeitemod.item.ModItems;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class JadeItemBlock extends BaseEntityBlock {

    public static final VoxelShape SHAPE = Block.box(4, 0, 4, 12, 4, 12);
    public static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);
    private static final int ITEMS_PER_JADE = 4;
    private static final int REQUIRED_HITS = 3;

    private static final Map<BlockPos, Integer> HIT_MAP = new HashMap<>();

    private static final Map<BlockPos, Long> RECENT_PLAYER_DESTROY_JADE = new ConcurrentHashMap<>();
    private static final long PLAYER_DROP_TIMEOUT = 4L;

    private static final Set<BlockPos> PIECES_ALREADY_DROPPED =
            Collections.newSetFromMap(new ConcurrentHashMap<>());

    public JadeItemBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(COUNT, 1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(COUNT);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack item = player.getItemInHand(hand);

        if (item.getItem() == ModItems.JADE.get()) {
            int count = state.getValue(COUNT);
            if (count < 4) {
                level.setBlock(pos, state.setValue(COUNT, count + 1), 3);
                if (!player.isCreative()) {
                    item.shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (!level.isClientSide && entity instanceof Player player) {
            if (player.fallDistance > 0.5F) {
                int currentHits = HIT_MAP.getOrDefault(pos, 0) + 1;
                HIT_MAP.put(pos, currentHits);

                if (currentHits >= REQUIRED_HITS) {
                    int count = state.getValue(COUNT);
                    PIECES_ALREADY_DROPPED.add(pos);
                    level.destroyBlock(pos, false);
                    Block.popResource(level, pos,
                            new ItemStack(ModItems.JADE_PIECES.get(), count * ITEMS_PER_JADE));
                    HIT_MAP.remove(pos);
                }
            }
        }
        super.stepOn(level, pos, state, entity);
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide) {
            RECENT_PLAYER_DESTROY_JADE.put(pos.immutable(), level.getGameTime());
            int count = state.getValue(COUNT);
            Block.popResource(level, pos, new ItemStack(ModItems.JADE.get(), count));
        }
        super.playerWillDestroy(level, pos, state, player);
    }


    @Override
    public void onRemove(BlockState oldState, Level level, BlockPos pos,
                         BlockState newState, boolean isMoving) {
        if (!oldState.is(newState.getBlock())) {
            Long time = RECENT_PLAYER_DESTROY_JADE.get(pos);
            if (time != null) {
                long delta = level.getGameTime() - time;
                if (delta <= PLAYER_DROP_TIMEOUT) {
                    RECENT_PLAYER_DESTROY_JADE.remove(pos);
                    super.onRemove(oldState, level, pos, newState, isMoving);
                    return;
                } else {
                    RECENT_PLAYER_DESTROY_JADE.remove(pos);
                }
            }

            if (PIECES_ALREADY_DROPPED.remove(pos)) {
                HIT_MAP.remove(pos);
                super.onRemove(oldState, level, pos, newState, isMoving);
                return;
            }

            if (!level.isClientSide) {
                int count = oldState.getValue(COUNT);
                Block.popResource(level, pos, new ItemStack(ModItems.JADE_PIECES.get(), count * ITEMS_PER_JADE));
            }

            HIT_MAP.remove(pos);
        }
        super.onRemove(oldState, level, pos, newState, isMoving);
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return new ItemStack(ModItems.JADE.get());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return null;
    }
}