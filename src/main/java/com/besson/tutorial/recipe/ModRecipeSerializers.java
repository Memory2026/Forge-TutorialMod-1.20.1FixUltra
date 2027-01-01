package com.besson.tutorial.recipe;

import com.besson.tutorial.TutorialMod;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, TutorialMod.MOD_ID);

    // 火焰冰以太套的锻造配方：在锻造台合成时直接写入满级附魔
    public static final RegistryObject<RecipeSerializer<?>> FIRE_ETHER_SMITHING =
            RECIPE_SERIALIZERS.register("fire_ether_smithing", FireEtherSmithingRecipeSerializer::new);

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
