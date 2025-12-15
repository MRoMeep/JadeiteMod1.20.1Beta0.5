package net.mrmeep.jadeitemod.datagen.loot;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.item.ModItems;
import net.mrmeep.jadeitemod.loot.AddItemModifier;
import net.mrmeep.jadeitemod.loot.AddSusGravelItemModifier;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {


    public ModGlobalLootModifiersProvider(PackOutput output) {
        super(output, Jadeite_Mod.MOD_ID);
    }

    @Override
    protected void start() {
        add("elder_guardian_eye_drop", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("minecraft:entities/elder_guardian")).build()
        }, ModItems.ELDER_GUARDIAN_EYE.get()));

        add("dirty_jade_from_common", new AddSusGravelItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("minecraft:archaeology/trail_ruins_common")).build()
        }, ModItems.DIRTY_JADE.get()));

        add("dirty_jade_from_rare", new AddSusGravelItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("minecraft:archaeology/trail_ruins_rare")).build()
        }, ModItems.DIRTY_JADE.get()));
    }
}
