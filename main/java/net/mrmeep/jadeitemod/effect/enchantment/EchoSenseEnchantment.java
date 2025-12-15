package net.mrmeep.jadeitemod.effect.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.mrmeep.jadeitemod.item.ModItems;

public class EchoSenseEnchantment extends Enchantment {

    public EchoSenseEnchantment(Rarity rarity, EnchantmentCategory category, EquipmentSlot... slots) {
        super(rarity, category, slots);
    }

    @Override
    public int getMaxLevel() {
        return 2;
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        return stack.getItem() == ModItems.RELIC_OF_MURMURS.get();
    }

    @Override
    public boolean isTreasureOnly() {
        return true;
    }
}