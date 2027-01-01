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

public class FireEtherPickaxeItem extends DiggerItem {
    public FireEtherPickaxeItem(Tier pTier, float pAttackDamageModifier, float pAttackSpeedModifier, Properties pProperties) {
        super(pAttackDamageModifier, pAttackSpeedModifier, pTier, BlockTags.MINEABLE_WITH_PICKAXE, pProperties);
    }

    @Override
    public boolean isCorrectToolForDrops(BlockState pBlockState) {
        return true;
    }

    // Forge 的采集判定走 ItemStack 重载（DiggerItem 已重写），必须一并重写才会真正生效
    @Override
    public boolean isCorrectToolForDrops(ItemStack pStack, BlockState pState) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
        pTooltipComponents.add(Component.translatable(Screen.hasShiftDown()
                ? "tooltip.tutorial.fire_ether_pickaxe.shift"
                : "tooltip.tutorial.fire_ether_pickaxe"));
    }
}
