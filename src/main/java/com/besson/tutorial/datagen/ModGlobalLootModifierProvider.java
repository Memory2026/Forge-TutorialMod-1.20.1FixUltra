package com.besson.tutorial.datagen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.item.ModItems;
import com.besson.tutorial.loot.SmeltItemModifier;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraftforge.common.data.GlobalLootModifierProvider;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifierProvider(PackOutput output) {
        super(output, TutorialMod.MOD_ID);
    }

    @Override
    protected void start() {
        // 1. 为普通火矿稿添加烧炼（代码非常简洁）
        add("smelt_from_fire_ether_pickaxe", new SmeltItemModifier(new LootItemCondition[] {
                MatchTool.toolMatches(ItemPredicate.Builder.item()
                        .of(ModItems.FIRE_ETHER_PICKAXE.get())).build()
        }));

        // 2. 为你的新全能工具添加烧炼
        add("smelt_from_pickaxe_axe_item", new SmeltItemModifier(new LootItemCondition[] {
                MatchTool.toolMatches(ItemPredicate.Builder.item()
                        .of(ModItems.PICKAXE_AXE_ITEM.get())).build()
        }));
    }
}
