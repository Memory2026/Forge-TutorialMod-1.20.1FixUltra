package com.besson.tutorial.item.custom;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.List;

public class PickaxeAxeItem extends DiggerItem {
    public PickaxeAxeItem(Tier pTier, float pAttackDamageModifier, float pAttackSpeedModifier, Properties pProperties) {
        // 基础设为稿子挖掘
        super(pAttackDamageModifier, pAttackSpeedModifier, pTier, BlockTags.MINEABLE_WITH_PICKAXE, pProperties);
    }

    // 同时支持斧头和稿子的挖掘速度
    @Override
    public float getDestroySpeed(ItemStack pStack, BlockState pState) {
        return pState.is(BlockTags.MINEABLE_WITH_AXE) || pState.is(BlockTags.MINEABLE_WITH_PICKAXE) ? this.speed : 1.0F;
    }

    // 同时支持斧头和稿子的掉落判定
    @Override
    public boolean isCorrectToolForDrops(BlockState pBlockState) {
        return pBlockState.is(BlockTags.MINEABLE_WITH_AXE) || pBlockState.is(BlockTags.MINEABLE_WITH_PICKAXE);
    }

    // Forge 的采集判定走 ItemStack 重载（DiggerItem 已重写），必须一并重写斧头方块才会掉落
    @Override
    public boolean isCorrectToolForDrops(ItemStack pStack, BlockState pState) {
        return pState.is(BlockTags.MINEABLE_WITH_AXE) || pState.is(BlockTags.MINEABLE_WITH_PICKAXE);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
        if (Screen.hasShiftDown()) {
            pTooltipComponents.add(Component.translatable("tooltip.tutorial.pickaxe_axe.shift"));
        } else {
            pTooltipComponents.add(Component.translatable("tooltip.tutorial.pickaxe_axe"));
        }
    }
}
