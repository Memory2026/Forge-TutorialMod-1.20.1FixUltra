package com.besson.tutorial.event;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.item.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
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

            // 2. 检查手中拿的是不是你的自定义工具（剑或全能工具）
            if (heldItem.is(ModItems.FIRE_ETHER_SWORD.get()) || heldItem.is(ModItems.PICKAXE_AXE_ITEM.get())) {

                LivingEntity target = event.getEntity();

                // 3. 强制在服务端设置着火
                // 如果是在服务端，设置 5 秒燃烧
                if (!attacker.level().isClientSide()) {
                    target.setSecondsOnFire(5);

                    // 可选：如果你想让火更猛一点，可以手动加一点点额外火焰伤害
                    // target.hurt(attacker.damageSources().onFire(), 1.0f);
                }
            }
        }
    }
}
