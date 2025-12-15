package net.mrmeep.jadeitemod.effect.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;

public class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, Jadeite_Mod.MOD_ID);

    public static final RegistryObject<Enchantment> ECHO_SENSE =
            ENCHANTMENTS.register("echo_sense",
                    () -> new EchoSenseEnchantment(
                            Enchantment.Rarity.RARE,
                            EnchantmentCategory.WEAPON,
                            EquipmentSlot.MAINHAND
                    ));

    public static final RegistryObject<Enchantment> REAL_GUARDIAN =
            ENCHANTMENTS.register("real_guardian",
                    () -> new RealGuardianEnchantment());


    public static void register(IEventBus eventBus) {
        ENCHANTMENTS.register(eventBus);
    }
}
