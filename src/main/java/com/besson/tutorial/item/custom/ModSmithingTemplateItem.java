package com.besson.tutorial.item.custom;

import com.besson.tutorial.TutorialMod;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.SmithingTemplateItem;

import java.util.List;

/**
 * 自定义锻造模板：继承原版 SmithingTemplateItem，这样锻造台会显示对应的
 * 空槽位图标与槽位提示文字；同时重写描述 ID，让物品名称使用自己的翻译键
 * 而不是原版统一的 item.minecraft.smithing_template。
 */
public class ModSmithingTemplateItem extends SmithingTemplateItem {
    private static final List<ResourceLocation> ARMOR_BASE_ICONS = List.of(
            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_helmet"),
            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_chestplate"),
            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_leggings"),
            ResourceLocation.withDefaultNamespace("item/empty_armor_slot_boots"));

    private static final List<ResourceLocation> MATERIAL_ADDITION_ICONS = List.of(
            ResourceLocation.withDefaultNamespace("item/empty_slot_amethyst_shard"));

    private final String descriptionId;

    private ModSmithingTemplateItem(String name, String keyPrefix) {
        super(
                Component.translatable(keyPrefix + ".applies_to").withStyle(ChatFormatting.BLUE),
                Component.translatable(keyPrefix + ".ingredients").withStyle(ChatFormatting.BLUE),
                Component.translatable(keyPrefix + ".upgrade").withStyle(ChatFormatting.GRAY),
                Component.translatable(keyPrefix + ".base_slot_description"),
                Component.translatable(keyPrefix + ".additions_slot_description"),
                ARMOR_BASE_ICONS,
                MATERIAL_ADDITION_ICONS);
        this.descriptionId = Util.makeDescriptionId("item", ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name));
    }

    public static ModSmithingTemplateItem createIceEtherTemplate() {
        return new ModSmithingTemplateItem("ice_ether_upgrade_smithing_template",
                "item.tutorial_mod.smithing_template.ice_ether");
    }

    public static ModSmithingTemplateItem createFireEtherTemplate() {
        return new ModSmithingTemplateItem("fire_ether_upgrade_smithing_template",
                "item.tutorial_mod.smithing_template.fire_ether");
    }

    @Override
    public String getDescriptionId() {
        return this.descriptionId;
    }
}
