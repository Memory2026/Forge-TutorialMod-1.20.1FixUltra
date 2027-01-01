package com.besson.tutorial.recipe;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class FireEtherSmithingRecipeSerializer implements RecipeSerializer<FireEtherSmithingRecipe> {
    @Override
    public FireEtherSmithingRecipe fromJson(ResourceLocation pRecipeId, JsonObject pJson) {
        Ingredient template = Ingredient.fromJson(GsonHelper.getNonNull(pJson, "template"));
        Ingredient base = Ingredient.fromJson(GsonHelper.getNonNull(pJson, "base"));
        Ingredient addition = Ingredient.fromJson(GsonHelper.getNonNull(pJson, "addition"));
        ItemStack result = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(pJson, "result"));
        return new FireEtherSmithingRecipe(pRecipeId, template, base, addition, result);
    }

    @Override
    public FireEtherSmithingRecipe fromNetwork(ResourceLocation pRecipeId, FriendlyByteBuf pBuffer) {
        Ingredient template = Ingredient.fromNetwork(pBuffer);
        Ingredient base = Ingredient.fromNetwork(pBuffer);
        Ingredient addition = Ingredient.fromNetwork(pBuffer);
        ItemStack result = pBuffer.readItem();
        return new FireEtherSmithingRecipe(pRecipeId, template, base, addition, result);
    }

    @Override
    public void toNetwork(FriendlyByteBuf pBuffer, FireEtherSmithingRecipe pRecipe) {
        pRecipe.getTemplateIngredient().toNetwork(pBuffer);
        pRecipe.getBaseIngredient().toNetwork(pBuffer);
        pRecipe.getAdditionIngredient().toNetwork(pBuffer);
        pBuffer.writeItem(pRecipe.getResultItem(null));
    }
}
