package net.mrmeep.jadeitemod.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.item.custom.*;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Jadeite_Mod.MOD_ID);

    public static final RegistryObject<Item> JADE = ITEMS.register("jade",
            () -> new JadeItem(new Item.Properties()));
    public static final RegistryObject<Item> DIRTY_JADE = ITEMS.register("dirty_jade",
            () -> new DirtyJadeItem(new Item.Properties()));
    public static final RegistryObject<Item> JADE_PEARL = ITEMS.register("jade_pearl",
            () -> new Item( new Item.Properties()));

    public static final RegistryObject<Item> JADE_PIECES = ITEMS.register("jade_pieces",
            () -> new Item( new Item.Properties()));

    public static final RegistryObject<Item> JADE_DUST = ITEMS.register("jade_dust",
            () -> new Item( new Item.Properties()));
    public static final RegistryObject<Item> JADEITE_BONE_MEAL = ITEMS.register("jadeite_bone_meal",
            () -> new JadeiteBoneMealItem(new Item.Properties()));

    public static final RegistryObject<Item> MURMURMINT = ITEMS.register("murmurmint",
            () -> new Item( new Item.Properties().food(ModFoods.MURMURMINT)));

    public static final RegistryObject<Item> ELDER_GUARDIAN_EYE = ITEMS.register("elder_guardian_eye",
            () -> new Item( new Item.Properties()));

    public static final RegistryObject<Item> ORCHID = ITEMS.register("orchid",
            () -> new OrchidItem(new Item.Properties()));

    public static final RegistryObject<Item> RELIC_OF_MURMURS = ITEMS.register("relic_of_murmurs",
            () -> new RelicOfMurmursItem(new Item.Properties().durability(120)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
