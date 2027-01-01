package com.besson.tutorial.item;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.item.custom.*;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MOD_ID);

    public static final RegistryObject<Item> ICE_ETHER =
            ITEMS.register("ice_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_ICE_ETHER =
            ITEMS.register("raw_ice_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CARDBOARD =
            ITEMS.register("material/cardboard", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CORN =
            ITEMS.register("corn", () -> new Item(new Item.Properties().food(ModFoods.CORN)));
    public static final RegistryObject<Item> STRAWBERRY =
            ITEMS.register("strawberry", () -> new Item(new Item.Properties().food(ModFoods.STRAWBERRY)));
    public static final RegistryObject<Item> CHEESE =
            ITEMS.register("cheese", () -> new Item(new Item.Properties().food(ModFoods.CHEESE)));

    public static final RegistryObject<Item> ANTHRACITE =
            ITEMS.register("anthracite", () -> new ModFuelItem(new Item.Properties(), 1600));

    public static final RegistryObject<Item> PROSPECTOR =
            ITEMS.register("prospector", () -> new ProspectorItem(new Item.Properties().durability(127)));

    public static final RegistryObject<Item> FIRE_ETHER =
            ITEMS.register("fire_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_SWORD = ITEMS.register("fire_ether_sword",
            () -> new FireEtherSwordItem(ModToolTiers.FIRE_ETHER, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_PICKAXE = ITEMS.register("fire_ether_pickaxe",
            () -> new FireEtherPickaxeItem(ModToolTiers.FIRE_ETHER, 3.0f, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_SHOVEL = ITEMS.register("fire_ether_shovel",
            () -> new FireEtherShovelItem(ModToolTiers.FIRE_ETHER, 3.0f, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_AXE = ITEMS.register("fire_ether_axe",
            () -> new FireEtherAxeItem(ModToolTiers.FIRE_ETHER, 3.0f, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_HOE = ITEMS.register("fire_ether_hoe",
            () -> new FireEtherHoeItem(ModToolTiers.FIRE_ETHER, 3, -2.4f, new Item.Properties()));

    public static final RegistryObject<Item> PICKAXE_AXE_ITEM = ITEMS.register("pickaxe_axe_item",
            () -> new PickaxeAxeItem(ModToolTiers.FIRE_ETHER, 4.0f, -3.0f, new Item.Properties()));

    // 锻造模板
    public static final RegistryObject<Item> ICE_ETHER_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("ice_ether_upgrade_smithing_template",
            ModSmithingTemplateItem::createIceEtherTemplate);
    public static final RegistryObject<Item> FIRE_ETHER_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("fire_ether_upgrade_smithing_template",
            ModSmithingTemplateItem::createFireEtherTemplate);

    public static final RegistryObject<Item> ICE_ETHER_HELMET = ITEMS.register("ice_ether_helmet",
            () -> new CustomArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_CHESTPLATE = ITEMS.register("ice_ether_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_LEGGINGS = ITEMS.register("ice_ether_leggings",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_BOOTS = ITEMS.register("ice_ether_boots",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.BOOTS, new Item.Properties()));

    // 火焰以太护甲
    public static final RegistryObject<Item> FIRE_ETHER_HELMET = ITEMS.register("fire_ether_helmet",
            () -> new CustomArmorItem(ModFireEtherMaterial.FIRE_ETHER, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_CHESTPLATE = ITEMS.register("fire_ether_chestplate",
            () -> new ArmorItem(ModFireEtherMaterial.FIRE_ETHER, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_LEGGINGS = ITEMS.register("fire_ether_leggings",
            () -> new ArmorItem(ModFireEtherMaterial.FIRE_ETHER, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_BOOTS = ITEMS.register("fire_ether_boots",
            () -> new ArmorItem(ModFireEtherMaterial.FIRE_ETHER, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
