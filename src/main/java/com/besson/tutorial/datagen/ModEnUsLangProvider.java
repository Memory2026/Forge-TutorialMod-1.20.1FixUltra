package com.besson.tutorial.datagen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, TutorialMod.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.ICE_ETHER.get(), "Ice Ether");
        add(ModItems.RAW_ICE_ETHER.get(), "Raw Ice Ether");
        add(ModItems.CARDBOARD.get(), "Cardboard");

        add(ModItems.CORN.get(), "Corn");
        add(ModItems.STRAWBERRY.get(), "Strawberry");
        add(ModItems.CHEESE.get(), "Cheese");

        add(ModBlocks.ANTHRACITE_ORE.get(), "Anthracite Ore");
        add(ModItems.ANTHRACITE.get(), "Anthracite");
        add(ModBlocks.MAGMA_BLOCK.get(), "Magma Block");

        add(ModItems.PROSPECTOR.get(), "Prospector");

        add(ModBlocks.ICE_ETHER_BLOCK.get(), "Ice Ether Block");
        add(ModBlocks.RAW_ICE_ETHER_BLOCK.get(), "Raw Ice Ether Block");
        add(ModBlocks.ICE_ETHER_ORE.get(), "Ice Ether Ore");

        add(ModBlocks.ICE_ETHER_STAIRS.get(), "Ice Ether Stairs");
        add(ModBlocks.ICE_ETHER_SLAB.get(), "Ice Ether Slab");
        add(ModBlocks.ICE_ETHER_BUTTON.get(), "Ice Ether Button");
        add(ModBlocks.ICE_ETHER_PRESSURE_PLATE.get(), "Ice Ether Pressure Plate");
        add(ModBlocks.ICE_ETHER_FENCE.get(), "Ice Ether Fence");
        add(ModBlocks.ICE_ETHER_FENCE_GATE.get(), "Ice Ether Fence Gate");
        add(ModBlocks.ICE_ETHER_WALL.get(), "Ice Ether Wall");
        add(ModBlocks.ICE_ETHER_DOOR.get(), "Ice Ether Door");
        add(ModBlocks.ICE_ETHER_TRAPDOOR.get(), "Ice Ether Trapdoor");

        add(ModItems.FIRE_ETHER.get(), "Fire Ether");
        add(ModItems.FIRE_ETHER_HOE.get(), "Fire Ether Hoe");
        add(ModItems.FIRE_ETHER_AXE.get(), "Fire Ether Axe");
        add(ModItems.FIRE_ETHER_PICKAXE.get(), "Fire Ether Pickaxe");
        add(ModItems.FIRE_ETHER_SHOVEL.get(), "Fire Ether Shovel");
        add(ModItems.FIRE_ETHER_SWORD.get(), "Fire Ether Sword");

        add(ModItems.PICKAXE_AXE_ITEM.get(), "Pickaxe Axe");

        add(ModItems.ICE_ETHER_UPGRADE_SMITHING_TEMPLATE.get(), "Ice Ether Upgrade Smithing Template");
        add(ModItems.FIRE_ETHER_UPGRADE_SMITHING_TEMPLATE.get(), "Fire Ether Upgrade Smithing Template");

        add(ModItems.ICE_ETHER_HELMET.get(), "Ice Ether Helmet");
        add(ModItems.ICE_ETHER_CHESTPLATE.get(), "Ice Ether Chestplate");
        add(ModItems.ICE_ETHER_LEGGINGS.get(), "Ice Ether Leggings");
        add(ModItems.ICE_ETHER_BOOTS.get(), "Ice Ether Boots");

        add(ModItems.FIRE_ETHER_HELMET.get(), "Fire Ether Helmet");
        add(ModItems.FIRE_ETHER_CHESTPLATE.get(), "Fire Ether Chestplate");
        add(ModItems.FIRE_ETHER_LEGGINGS.get(), "Fire Ether Leggings");
        add(ModItems.FIRE_ETHER_BOOTS.get(), "Fire Ether Boots");

        add("item.tutorial_mod.smithing_template.ice_ether.applies_to", "Diamond Armor");
        add("item.tutorial_mod.smithing_template.ice_ether.ingredients", "Ice Ether");
        add("item.tutorial_mod.smithing_template.ice_ether.upgrade", "Ice Ether Upgrade");
        add("item.tutorial_mod.smithing_template.ice_ether.base_slot_description", "Add diamond armor");
        add("item.tutorial_mod.smithing_template.ice_ether.additions_slot_description", "Add Ice Ether");
        add("item.tutorial_mod.smithing_template.fire_ether.applies_to", "Ice Ether Armor");
        add("item.tutorial_mod.smithing_template.fire_ether.ingredients", "Fire Ether");
        add("item.tutorial_mod.smithing_template.fire_ether.upgrade", "Fire Ether Upgrade");
        add("item.tutorial_mod.smithing_template.fire_ether.base_slot_description", "Add Ice Ether armor");
        add("item.tutorial_mod.smithing_template.fire_ether.additions_slot_description", "Add Fire Ether");

        add("tooltip.tutorial.fire_ether_axe", "Hold §6§n§l§oSHIFT§r§r§r§r for more info!");
        add("tooltip.tutorial.fire_ether_axe.shift", "This tool can be used as both an axe and a pickaxe");
        add("tooltip.tutorial.fire_ether_hoe", "Hold §6§n§l§oSHIFT§r§r§r§r for more info!");
        add("tooltip.tutorial.fire_ether_hoe.shift", "This tool can be used as both a hoe and a pickaxe");
        add("tooltip.tutorial.fire_ether_pickaxe", "Hold §6§n§l§oSHIFT§r§r§r§r for more info!");
        add("tooltip.tutorial.fire_ether_pickaxe.shift", "This tool can be used as both a pickaxe and an axe");
        add("tooltip.tutorial.fire_ether_shovel", "Hold §6§n§l§oSHIFT§r§r§r§r for more info!");
        add("tooltip.tutorial.fire_ether_shovel.shift", "This tool can mine all blocks");

        add("tooltip.tutorial.pickaxe_axe.shift", "This is a item that can be used as a pickaxe and an axe");
        add("tooltip.tutorial.pickaxe_axe", "Hold §6§n§l§oSHIFT§r§r§r§r for more info!");

        add("itemGroup.tutorial_tab", "Tutorial Tab");
        add("itemGroup.material", "Material");
    }
}
