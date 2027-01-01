package com.besson.tutorial.event;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.item.ModItems;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TutorialMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    @SubscribeEvent
    public static void onFireToolAttack(LivingHurtEvent event) {
        // 1. 检查攻击来源是否是生物（玩家或怪物）
        if (event.getSource().getEntity() instanceof LivingEntity attacker) {

            // 获取攻击者手中的物品
            ItemStack heldItem = attacker.getMainHandItem();

            // 2. 检查手中拿的是不是你的自定义工具（剑、镐、锹、斧、全能工具）
            if (isFireEtherTool(heldItem)) {

                LivingEntity target = event.getEntity();

                // 3. 强制在服务端设置着火
                // 如果是在服务端，设置 5 秒燃烧
                if (!attacker.level().isClientSide()) {
                    target.setSecondsOnFire(5);
                }
            }
        }
    }

    /**
     * 掉落表事件：使用火焰以太工具击杀生物时，额外增加 1 点抢夺等级（掉落物增加）。
     * 主手或副手持有火焰以太系列工具均可触发。
     */
    @SubscribeEvent
    public static void onLootingLevel(LootingLevelEvent event) {
        DamageSource damageSource = event.getDamageSource();
        if (damageSource == null) {
            return;
        }
        if (!(damageSource.getEntity() instanceof LivingEntity attacker)) {
            return;
        }

        ItemStack mainHand = attacker.getMainHandItem();
        ItemStack offHand = attacker.getOffhandItem();

        if (isFireEtherTool(mainHand) || isFireEtherTool(offHand)) {
            event.setLootingLevel(event.getLootingLevel() + 1);
        }
    }

    private static boolean isFireEtherTool(ItemStack stack) {
        return stack.is(ModItems.FIRE_ETHER_SWORD.get())
                || stack.is(ModItems.FIRE_ETHER_PICKAXE.get())
                || stack.is(ModItems.FIRE_ETHER_SHOVEL.get())
                || stack.is(ModItems.FIRE_ETHER_AXE.get())
                || stack.is(ModItems.PICKAXE_AXE_ITEM.get());
    }
}
