package net.mrmeep.jadeitemod.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class DirtyJadeItem extends Item {
    public DirtyJadeItem(Properties props) {
        super(props);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.getOrCreateTag().contains("WashProgress");
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        int progress = stack.getOrCreateTag().getInt("WashProgress");
        return Math.min(13, progress * 13 / 3);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x79BFC7;
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return stack.getOrCreateTag().contains("WashProgress") ? 1 : 64;
    }
}
