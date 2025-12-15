package net.mrmeep.jadeitemod.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Jadeite_Mod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.JADE_BLOCK);
        blockWithItem(ModBlocks.JADE_SCHIST);
    }
    private void blockWithItem(RegistryObject<Block> blcokRegistryObject) {
        simpleBlockWithItem(blcokRegistryObject.get(), cubeAll(blcokRegistryObject.get()));
    }

}
