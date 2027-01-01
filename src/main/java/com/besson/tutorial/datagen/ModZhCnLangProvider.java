package com.besson.tutorial.datagen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {

    public ModZhCnLangProvider(PackOutput output) {
        super(output, TutorialMod.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.ICE_ETHER.get(), "寒冰灵气");
        add(ModItems.RAW_ICE_ETHER.get(), "寒晶精气");
        add(ModItems.CARDBOARD.get(), "硬纸板");

        add(ModItems.CORN.get(), "玉米");
        add(ModItems.STRAWBERRY.get(), "草莓");
        add(ModItems.CHEESE.get(), "奶酪");

        add(ModBlocks.ANTHRACITE_ORE.get(), "无烟煤矿石");
        add(ModItems.ANTHRACITE.get(), "无烟煤");
        add(ModBlocks.MAGMA_BLOCK.get(), "岩浆块");

        add(ModItems.PROSPECTOR.get(), "勘探者");

        add(ModBlocks.ICE_ETHER_BLOCK.get(), "冰以太块");
        add(ModBlocks.RAW_ICE_ETHER_BLOCK.get(), "原始冰以太块");
        add(ModBlocks.ICE_ETHER_ORE.get(), "极光晶矿");

        add(ModBlocks.ICE_ETHER_STAIRS.get(), "玄冰云阶");
        add(ModBlocks.ICE_ETHER_SLAB.get(), "冰晶玄能石板");
        add(ModBlocks.ICE_ETHER_BUTTON.get(), "冰以太按钮");
        add(ModBlocks.ICE_ETHER_PRESSURE_PLATE.get(), "冰态乙醚压力板");
        add(ModBlocks.ICE_ETHER_FENCE.get(), "冰以太围栏");
        add(ModBlocks.ICE_ETHER_FENCE_GATE.get(), "冰晶以太门栏");
        add(ModBlocks.ICE_ETHER_WALL.get(), "极冻虚空壁");
        add(ModBlocks.ICE_ETHER_DOOR.get(), "极光次元门");
        add(ModBlocks.ICE_ETHER_TRAPDOOR.get(), "寒霜虚空暗门");

        add(ModItems.FIRE_ETHER.get(), "火焰灵气");
        add(ModItems.FIRE_ETHER_HOE.get(), "三昧真火锄");
        add(ModItems.FIRE_ETHER_AXE.get(), "真火玄斧");
        add(ModItems.FIRE_ETHER_PICKAXE.get(), "烈焰虚空镐");
        add(ModItems.FIRE_ETHER_SHOVEL.get(), "灵焰铲");
        add(ModItems.FIRE_ETHER_SWORD.get(), "炎灵剑");

        add(ModItems.PICKAXE_AXE_ITEM.get(), "斧 & 镐");

        add(ModItems.ICE_ETHER_UPGRADE_SMITHING_TEMPLATE.get(), "冰以太升级锻造模板");
        add(ModItems.FIRE_ETHER_UPGRADE_SMITHING_TEMPLATE.get(), "火焰冰以太升级锻造模板");

        add(ModItems.ICE_ETHER_HELMET.get(), "寒冰灵能头盔");
        add(ModItems.ICE_ETHER_CHESTPLATE.get(), "寒空胸铠");
        add(ModItems.ICE_ETHER_LEGGINGS.get(), "极寒虚空胫甲");
        add(ModItems.ICE_ETHER_BOOTS.get(), "寒界步靴");

        add(ModItems.FIRE_ETHER_HELMET.get(), "火焰以太头盔");
        add(ModItems.FIRE_ETHER_CHESTPLATE.get(), "火焰以太胸甲");
        add(ModItems.FIRE_ETHER_LEGGINGS.get(), "火焰以太护腿");
        add(ModItems.FIRE_ETHER_BOOTS.get(), "火焰以太靴子");

        add("item.tutorial_mod.smithing_template.ice_ether.applies_to", "钻石盔甲");
        add("item.tutorial_mod.smithing_template.ice_ether.ingredients", "寒冰灵气");
        add("item.tutorial_mod.smithing_template.ice_ether.upgrade", "冰以太升级");
        add("item.tutorial_mod.smithing_template.ice_ether.base_slot_description", "放入钻石盔甲");
        add("item.tutorial_mod.smithing_template.ice_ether.additions_slot_description", "放入寒冰灵气");
        add("item.tutorial_mod.smithing_template.fire_ether.applies_to", "冰以太盔甲");
        add("item.tutorial_mod.smithing_template.fire_ether.ingredients", "火焰灵气");
        add("item.tutorial_mod.smithing_template.fire_ether.upgrade", "火焰冰以太升级");
        add("item.tutorial_mod.smithing_template.fire_ether.base_slot_description", "放入冰以太盔甲");
        add("item.tutorial_mod.smithing_template.fire_ether.additions_slot_description", "放入火焰灵气");

        add("tooltip.tutorial.fire_ether_axe", "按住 §6§n§l§oShift§r§r§r§r 键获取更多信息！");
        add("tooltip.tutorial.fire_ether_axe.shift", "这把工具可以同时当作斧头和镐子使用");
        add("tooltip.tutorial.fire_ether_hoe", "按住 §6§n§l§oShift§r§r§r§r 键获取更多信息！");
        add("tooltip.tutorial.fire_ether_hoe.shift", "这把工具可以同时当作锄头和镐子使用");
        add("tooltip.tutorial.fire_ether_pickaxe", "按住 §6§n§l§oShift§r§r§r§r 键获取更多信息！");
        add("tooltip.tutorial.fire_ether_pickaxe.shift", "这把工具可以同时当作镐子和斧头使用");
        add("tooltip.tutorial.fire_ether_shovel", "按住 §6§n§l§oShift§r§r§r§r 键获取更多信息！");
        add("tooltip.tutorial.fire_ether_shovel.shift", "这把工具可以挖掘所有方块");

        add("tooltip.tutorial.pickaxe_axe.shift", "这是一个既可以当镐头又可以当斧头的物品");
        add("tooltip.tutorial.pickaxe_axe", "按住 §6§n§l§oShift§r§r§r§r 键获取更多信息！");

        add("itemGroup.tutorial_tab", "教程模组物品");
        add("itemGroup.material", "材料");
    }
}
