package com.besson.tutorial.tag;

import com.besson.tutorial.TutorialMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> SUGAR_TAG = bind("sugar_tag");
    public static final TagKey<Item> FIRE_ETHER_TOOL_TAG = bind("fire_ether_tool");
    public static final TagKey<Item> MAGMA_BLOCK_TAG = bind("magma_block");

    private static TagKey<Item> bind(String pName) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, pName));
    }
}
