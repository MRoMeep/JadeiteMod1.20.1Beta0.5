package net.mrmeep.jadeitemod.effect.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import net.mrmeep.jadeitemod.item.ModItems;

public class RealGuardianEnchantment extends Enchantment {
    public RealGuardianEnchantment() {
        super(Rarity.RARE, EnchantmentCategory.BREAKABLE, new EquipmentSlot[]{});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        // tylko Relic of Murmurs
        return stack.getItem() == ModItems.RELIC_OF_MURMURS.get();
    }

    @Override
    public boolean isTreasureOnly() {
        return false;
    }

    @Override
    public boolean isTradeable() {
        return true;
    }

    @Override
    public boolean isDiscoverable() {
        return true;
    }

    @Override
    public boolean checkCompatibility(Enchantment other) {
        return other != Enchantments.MENDING && other != ModEnchantments.ECHO_SENSE.get();
    }

}
