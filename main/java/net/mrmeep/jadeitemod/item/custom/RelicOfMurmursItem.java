package net.mrmeep.jadeitemod.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.mrmeep.jadeitemod.effect.enchantment.ModEnchantments;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public class RelicOfMurmursItem extends Item {

    public RelicOfMurmursItem(Properties properties) {
        super(properties);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            boolean hasGuardian = EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.REAL_GUARDIAN.get(), stack) > 0;
            int maxDamage = stack.getMaxDamage() - 1;

            if (hasGuardian && stack.getDamageValue() >= maxDamage) {
                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
            }

            int glowTime = 60;
            int cooldownTime = hasGuardian ? 200 : 100;
            int echoLevel = EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.ECHO_SENSE.get(), stack);

            // Echo Sense effect
            if (echoLevel > 0) {
                glowTime = echoLevel == 1 ? 80 : 160;
                int blindTime = echoLevel == 1 ? 80 : 40;
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, blindTime, 0, false, false, true));
            }

            // Glowing effect
            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class,
                    player.getBoundingBox().inflate(16));
            for (LivingEntity target : targets) {
                if (target != player) {
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, glowTime, 0, false, false, true));
                }
            }

            // cooldown
            player.getCooldowns().addCooldown(this, cooldownTime);

            if (!hasGuardian) {
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            } else if (stack.getDamageValue() < maxDamage) {
                stack.setDamageValue(stack.getDamageValue() + 1);
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @SubscribeEvent
    public void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;

        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();

        for (ItemStack stack : List.of(main, off)) {
            if (!(stack.getItem() instanceof RelicOfMurmursItem)) continue;

            boolean hasGuardian = EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.REAL_GUARDIAN.get(), stack) > 0;
            if (!hasGuardian) continue;

            int maxDamage = stack.getMaxDamage() - 1;
            int currentDamage = stack.getDamageValue();
            int incomingDamage = (int) event.getAmount();

            if (currentDamage < maxDamage) {
                int newDamage = Math.min(currentDamage + incomingDamage, maxDamage);
                stack.setDamageValue(newDamage);
                event.setAmount(0f);
                break;
            }
        }
    }

    @SubscribeEvent
    public void onKill(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;

        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();

        for (ItemStack stack : List.of(main, off)) {
            if (!(stack.getItem() instanceof RelicOfMurmursItem)) continue;

            if (stack.isDamaged()) {
                stack.setDamageValue(Math.max(stack.getDamageValue() - 2, 0));
            }
        }
    }
}
