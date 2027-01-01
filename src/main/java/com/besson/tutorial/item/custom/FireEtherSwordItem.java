package com.besson.tutorial.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import javax.annotation.Nullable;
import java.util.List;

public class FireEtherSwordItem extends SwordItem {
    public FireEtherSwordItem(Tier pTier, int pAttackDamageModifier, float pAttackSpeedModifier, Properties pProperties) {
        super(pTier, pAttackDamageModifier, pAttackSpeedModifier, pProperties);
    }

    @Override
    public boolean hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
        // !pAttacker.level().isClientSide() 的意思是：如果现在是在服务端执行
        // pAttacker.level() 获取攻击者所在的维度/世界
        if (!pAttacker.level().isClientSide()) {
            // 设置目标着火 5 秒
            // 只有在服务端设置，怪物才会真正扣血
            pTarget.setSecondsOnFire(20);
        }

        return super.hurtEnemy(pStack, pTarget, pAttacker);
    }
}
