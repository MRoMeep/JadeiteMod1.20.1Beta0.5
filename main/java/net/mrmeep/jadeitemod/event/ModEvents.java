package net.mrmeep.jadeitemod.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrmeep.jadeitemod.Jadeite_Mod;
import net.mrmeep.jadeitemod.block.ModBlocks;
import net.mrmeep.jadeitemod.effect.enchantment.ModEnchantments;
import net.mrmeep.jadeitemod.item.ModItems;

import java.util.List;

@Mod.EventBusSubscriber(modid = Jadeite_Mod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    @SubscribeEvent
    public static void onRightClickCauldron(PlayerInteractEvent.RightClickBlock event) {

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);

        if (!state.is(Blocks.WATER_CAULDRON)) return;

        int waterLevel = state.getValue(LayeredCauldronBlock.LEVEL);
        ItemStack hand = event.getItemStack();

        if (hand.getItem() == ModItems.DIRTY_JADE.get()) {
            if (!level.isClientSide) {
                Player player = event.getEntity();

                // odczytaj postęp
                int progress = hand.getOrCreateTag().getInt("WashProgress");
                progress++;

                if (progress == 1) {
                    // zamiana stackowalnego na niestackowalny z postępem 1
                    hand.shrink(1);
                    ItemStack single = new ItemStack(ModItems.DIRTY_JADE.get());
                    single.getOrCreateTag().putInt("WashProgress", 1);
                    player.getInventory().add(single);

                } else if (progress >= 3) {
                    // zamiana na jade i zużycie wody
                    hand.shrink(1);
                    player.getInventory().add(new ItemStack(ModItems.JADE.get()));

                    if (waterLevel > 0) {
                        int newLevel = waterLevel - 1;
                        if (newLevel == 0) {
                            level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
                        } else {
                            level.setBlock(pos, state.setValue(LayeredCauldronBlock.LEVEL, newLevel), 3);
                        }
                    }

                } else {
                    // zwiększ postęp na obecnym przedmiocie
                    hand.getOrCreateTag().putInt("WashProgress", progress);
                }

                level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            }

            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        }
    }

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event) {
        if(event.getType() == VillagerProfession.CLERIC) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            // Level 1
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.JADE_PEARL.get(), 2),
                    new ItemStack(Items.EMERALD, 1),
                    12, 2, 0.02f));

            // Level 4
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 18),
                    new ItemStack(ModItems.ELDER_GUARDIAN_EYE.get(), 1),
                    2, 24, 0.35f));
        }

        if(event.getType() == VillagerProfession.FARMER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            // Level 2
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.ORCHID.get(), 1),
                    new ItemStack(ModItems.MURMURMINT.get(), 8),
                    8, 4, 0.02f));

        }

        if (event.getType() == VillagerProfession.LIBRARIAN) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            // Echo Sense I
            ItemStack echoBook1 = EnchantedBookItem.createForEnchantment(
                    new EnchantmentInstance(ModEnchantments.ECHO_SENSE.get(), 1));

            // Echo Sense II
            ItemStack echoBook2 = EnchantedBookItem.createForEnchantment(
                    new EnchantmentInstance(ModEnchantments.ECHO_SENSE.get(), 2));

            // Real Guardian I
            ItemStack guardianBook = EnchantedBookItem.createForEnchantment(
                    new EnchantmentInstance(ModEnchantments.REAL_GUARDIAN.get(), 1));

            // Level 2 — Echo Sense I
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 26),
                    echoBook1,
                    3, 10, 0.35f));

            // Level 3 — Echo Sense II
            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    echoBook2,
                    2, 20, 0.3f));

            // Level 4 — Real Guardian I
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 40),
                    guardianBook,
                    1, 30, 0.35f));
        }

    }

    @SubscribeEvent
    public static void addCustomWanderingTrades(WandererTradesEvent event) {
        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();

        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 7),
                new ItemStack(ModItems.ORCHID.get(), 1),
                10, 5, 0.02f));

        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(ModBlocks.JADE_BLOCK.get(), 3),
                new ItemStack(Blocks.EMERALD_BLOCK, 2),
                7, 5, 0.40f));
    }
}