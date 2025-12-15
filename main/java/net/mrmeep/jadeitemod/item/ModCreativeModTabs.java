package net.mrmeep.jadeitemod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.block.ModBlocks;
import net.mrmeep.jadeitemod.effect.enchantment.ModEnchantments;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Jadeite_Mod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> JADEITEMOD_TAB = CREATIVE_MODE_TABS.register("jadeitemod_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.JADE.get()))
                    .title(Component.translatable("creativetab.jadeitemod_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.JADE.get());
                        pOutput.accept(ModItems.DIRTY_JADE.get());
                        pOutput.accept(ModItems.JADE_PEARL.get());
                        pOutput.accept(ModItems.JADE_DUST.get());
                        pOutput.accept(ModItems.JADE_PIECES.get());
                        pOutput.accept(ModItems.JADEITE_BONE_MEAL.get());
                        pOutput.accept(ModItems.RELIC_OF_MURMURS.get());
                        pOutput.accept(ModItems.MURMURMINT.get());
                        pOutput.accept(ModItems.ORCHID.get());

                        pOutput.accept(ModBlocks.JADEITE_FARMLAND.get());
                        pOutput.accept(ModBlocks.JADE_BLOCK.get());
                        pOutput.accept(ModBlocks.JADE_SCHIST.get());

                        pOutput.accept(EnchantedBookItem.createForEnchantment(
                                new EnchantmentInstance(ModEnchantments.ECHO_SENSE.get(), 1)));
                        pOutput.accept(EnchantedBookItem.createForEnchantment(
                                new EnchantmentInstance(ModEnchantments.ECHO_SENSE.get(), 2)));

                        pOutput.accept(EnchantedBookItem.createForEnchantment(
                                new EnchantmentInstance(ModEnchantments.REAL_GUARDIAN.get(), 1)));

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
