package net.mrmeep.jadeitemod.item;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.item.ModItems;

@Mod.EventBusSubscriber(modid = Jadeite_Mod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModVanillaTabEntries {

    @SubscribeEvent
    public static void onBuildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ELDER_GUARDIAN_EYE.get());
        }
    }
}
