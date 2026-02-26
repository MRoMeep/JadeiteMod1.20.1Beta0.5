package net.mrmeep.jadeitemod.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.block.entity.StandBlockEntity;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Jadeite_Mod.MOD_ID);

    public static final RegistryObject<BlockEntityType<StandBlockEntity>> STAND_BE =
            BLOCK_ENTITIES.register("stand_be", () -> BlockEntityType.Builder.of(StandBlockEntity::new,
                    ModBlocks.STAND.get()).build(null));
}