package net.mrmeep.jadeitemod.block;

import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.block.custom.JadeItemBlock;
import net.mrmeep.jadeitemod.block.custom.JadeiteFarmlandBlock;
import net.mrmeep.jadeitemod.block.custom.OrchidBlock;
import net.mrmeep.jadeitemod.item.ModItems;
import net.mrmeep.jadeitemod.sound.ModSounds;


import java.util.function.Supplier;

public class ModBlocks {
    public static  final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Jadeite_Mod.MOD_ID);

    public static final RegistryObject<Block> JADE_BLOCK = registerBlock("jade_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.EMERALD_BLOCK).sound(SoundType.METAL)));

    public static final RegistryObject<Block> JADE_SCHIST = registerBlock("jade_schist",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.EMERALD_ORE).sound(SoundType.STONE).requiresCorrectToolForDrops(), UniformInt.of(6, 9)));

    public static final RegistryObject<Block> JADEITE_FARMLAND = registerBlock("jadeite_farmland",
            () -> new JadeiteFarmlandBlock(BlockBehaviour.Properties.copy(Blocks.FARMLAND)));

    public static final RegistryObject<JadeItemBlock> JADE_ITEM_BLOCK = registerBlock("jade_item_block",
            () -> new JadeItemBlock(BlockBehaviour.Properties.copy(Blocks.TURTLE_EGG).sound(SoundType.DECORATED_POT)
                    .strength(0.0f)
                    .noOcclusion()
            ));

    public static final RegistryObject<Block> ORCHID_BLOCK = BLOCKS.register("orchid_block",
            () -> new OrchidBlock(BlockBehaviour.Properties.copy(Blocks.COCOA).sound(SoundType.GRASS)
                    .noCollission()
                    .randomTicks()
                    .strength(0.0F)
            ));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
