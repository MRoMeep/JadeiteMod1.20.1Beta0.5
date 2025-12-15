package net.mrmeep.jadeitemod.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.worldgen.ModBiomeModifiers;
import net.mrmeep.jadeitemod.worldgen.ModConfiguredFeatures;
import net.mrmeep.jadeitemod.worldgen.ModPlacedFeatures;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures:: bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures:: bootstrap)
            .add(ForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers:: bootstrap);


    public ModWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Jadeite_Mod.MOD_ID));
    }
}
