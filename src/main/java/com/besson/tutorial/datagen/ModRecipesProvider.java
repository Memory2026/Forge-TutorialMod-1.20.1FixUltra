       package com.besson.tutorial.datagen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.item.ModItems;
import com.besson.tutorial.tag.ModItemTags;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipesProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipesProvider(PackOutput pOutput) {
        super(pOutput);
    }

    // 这里包含需要熔炼的所有物品
    public static final List<ItemLike> ICE_ETHER_SMELTABLES = List.of(ModItems.RAW_ICE_ETHER.get(), ModBlocks.ICE_ETHER_ORE.get());
    private static final List<ItemLike> EXAMPLE_SMELTABLES = List.of(Items.DIAMOND, Items.GOLD_INGOT);

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        // 1. 普通熔炉熔炼
        oreSmelting(pWriter, ICE_ETHER_SMELTABLES, RecipeCategory.MISC, ModItems.ICE_ETHER.get(), 0.25F, 200, "ice_ether");
        // 2. 高炉熔炼 (注意这里改成了 oreBlasting)
        oreBlasting(pWriter, ICE_ETHER_SMELTABLES, RecipeCategory.MISC, ModItems.ICE_ETHER.get(), 0.25F, 100, "ice_ether");

        // 方块合成
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_ETHER_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.ICE_ETHER.get())
                .unlockedBy(getHasName(ModItems.ICE_ETHER.get()), has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

        // 分解方块
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ICE_ETHER.get(), 9)
                .requires(ModBlocks.ICE_ETHER_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.ICE_ETHER_BLOCK.get()), has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

        // 甜菜根做糖
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, Items.SUGAR, 3)
                .pattern("###")
                .define('#', ModItemTags.SUGAR_TAG)
                .unlockedBy(getHasName(Items.BEETROOT), has(Items.BEETROOT))
                .save(pWriter, TutorialMod.MOD_ID + ":" + "sugar_from_beetroot");

        // 简易合成演示
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_ETHER_ORE.get())
                .requires(ModItems.RAW_ICE_ETHER.get())
                .requires(Blocks.STONE)
                .unlockedBy(getHasName(ModItems.RAW_ICE_ETHER.get()), has(ModItems.RAW_ICE_ETHER.get()))
                .unlockedBy(getHasName(Blocks.STONE), has(Blocks.STONE))
                .save(pWriter);

        // ========== 核心：PROSPECTOR 合成配方 ==========
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.PROSPECTOR.get())
                .pattern("SDS")  // 第一行：深板岩、钻石、深板岩
                .pattern("SSS")  // 第二行：深板岩、深板岩、深板岩
                .pattern("SGS")  // 第三行：深板岩、金锭、深板岩
                .define('S', Ingredient.of(Items.DEEPSLATE)) // 深板岩
                .define('D', Ingredient.of(Items.DIAMOND))   // 钻石
                .define('G', Ingredient.of(Items.GOLD_INGOT))// 金锭
                .unlockedBy("has_diamond", has(Items.DIAMOND)) // 合成书解锁条件
                .save(pWriter); // 关键修复：用正确的参数名 pFinishedRecipeConsumer

        // ===================== ICE_ETHER 盔甲配方 =====================
        // 1. ICE_ETHER头盔配方（图案：EEE / E E）
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.ICE_ETHER_HELMET.get())
                .pattern("EEE")
                .pattern("E E")
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get())) // 绑定自定义ICE_ETHER物品
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get())) // 合成书解锁条件
                .save(pWriter); // 适配参数名consumer（避免找不到变量）

        // 2. ICE_ETHER胸甲配方（图案：E E / EEE / EEE）
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.ICE_ETHER_CHESTPLATE.get())
                .pattern("E E")
                .pattern("EEE")
                .pattern("EEE")
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get()))
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

        // 3. ICE_ETHER护腿配方（图案：EEE / E E / E E）
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.ICE_ETHER_LEGGINGS.get())
                .pattern("EEE")
                .pattern("E E")
                .pattern("E E")
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get()))
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

        // 4. ICE_ETHER靴子配方（图案：E E / E E）
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.ICE_ETHER_BOOTS.get())
                .pattern("E E")
                .pattern("E E")
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get()))
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

        // ===================== FIRE_ETHER 工具配方 =====================
        //镐子配方
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_PICKAXE.get())
                        .pattern("HZH")
                        .pattern(" M ")
                        .pattern(" M ")
                        .define('H', Ingredient.of(Items.REDSTONE))
                        .define('Z', Ingredient.of(Items.DIAMOND))
                        .define('M', Ingredient.of(Items.STICK))
                        .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                        .save(pWriter);
        //斧子配方
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_AXE.get())
                .pattern("HZ ")
                .pattern("HM ")
                .pattern(" M ")
                .define('H', Ingredient.of(Items.REDSTONE))
                .define('Z', Ingredient.of(Items.DIAMOND))
                .define('M', Ingredient.of(Items.STICK))
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(pWriter);
        //剑
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_SWORD.get())
                .pattern(" H ")
                .pattern(" Z ")
                .pattern(" M ")
                .define('H', Ingredient.of(Items.REDSTONE))
                .define('Z', Ingredient.of(Items.DIAMOND))
                .define('M', Ingredient.of(Items.STICK))
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(pWriter);

        //原锭配方
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.ICE_ETHER.get())
                .pattern("TQ ")
                .define('Q', Ingredient.of(Items.LAPIS_LAZULI))
                .define('T', Ingredient.of(Items.IRON_INGOT))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(pWriter);

        // ===================== ICE_ETHER 建筑方块配方 =====================
// 1. 墙（对应第一张图：中间2行各3个ICE_ETHER物品）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_WALL.get(), 6)
                //.pattern("   ") // 第1行：空
                .pattern("EEE") // 第2行：3个ICE_ETHER物品
                .pattern("EEE") // 第3行：3个ICE_ETHER物品
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get())) // 材料：ICE_ETHER物品
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get())) // 解锁条件：拥有ICE_ETHER
                .save(pWriter);

// 2. 活板门（对应第二张图：中间2行各3个ICE_ETHER方块）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_TRAPDOOR.get(), 6)
                //.pattern("   ") // 第1行：空
                .pattern("BBB") // 第2行：3个ICE_ETHER方块
                .pattern("BBB") // 第3行：3个ICE_ETHER方块
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料：ICE_ETHER方块
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get())) // 解锁条件：拥有ICE_ETHER方块
                .save(pWriter);

// 3. 门（对应第三张图：中间+第3行的第2、3列是ICE_ETHER方块）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_DOOR.get(), 6)
                .pattern(" BB") // 第1行：空
                .pattern(" BB") // 第2行：第2、3列是ICE_ETHER方块
                .pattern(" BB") // 第3行：第2、3列是ICE_ETHER方块
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料：ICE_ETHER方块
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

// 4. 栅栏（对应第四张图：中间行中间是方块，上下行左右是物品）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_FENCE.get(), 6)
                //.pattern("   ") // 第1行：空
                .pattern("EBE") // 第2行：左/右=物品，中间=方块
                .pattern("EBE") // 第3行：左/右=物品，中间=方块
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get()))   // 材料1：ICE_ETHER物品
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料2：ICE_ETHER方块
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

// 5. 栅栏门（对应第五张图：中间行中间是物品，上下行左右是方块）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_FENCE_GATE.get(), 6)
                //.pattern("   ") // 第1行：空
                .pattern("BEB") // 第2行：左/右=方块，中间=物品
                .pattern("BEB") // 第3行：左/右=方块，中间=物品
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料1：ICE_ETHER方块
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get()))   // 材料2：ICE_ETHER物品
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

// 6. 楼梯（对应第六张图：第1行第1列、第2行1-2列、第3行1-3列是方块）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_STAIRS.get(), 6)
                .pattern("B  ") // 第1行：第1列=方块
                .pattern("BB ") // 第2行：第1-2列=方块
                .pattern("BBB") // 第3行：第1-3列=方块
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料：ICE_ETHER方块
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

// 7. 台阶（对应第七张图：第3行3个方块）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_SLAB.get(), 6)
                //.pattern("   ") // 第1行：空
                //.pattern("   ") // 第2行：空
                .pattern("BBB") // 第3行：3个ICE_ETHER方块
                .define('B', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料：ICE_ETHER方块
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

        // ===================== ICE_ETHER 新增建筑方块配方 =====================
// 1. 按钮（对应第一张图：中间1格放ICE_ETHER物品）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_BUTTON.get(), 4)
                .pattern("   ")  // 第1行：空
                .pattern(" E ")  // 第2行：中间格=ICE_ETHER物品
                .pattern("   ")  // 第3行：空
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get())) // 材料：ICE_ETHER物品
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get())) // 解锁条件：拥有ICE_ETHER
                .save(pWriter);

// 2. 压力板（对应第二张图：第3行后2格放ICE_ETHER物品）
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.ICE_ETHER_PRESSURE_PLATE.get(), 2)
                .pattern("   ")  // 第1行：空
                .pattern("   ")  // 第2行：空
                .pattern(" EE")  // 第3行：第2、3格=ICE_ETHER物品
                .define('E', Ingredient.of(ModItems.ICE_ETHER.get())) // 材料：ICE_ETHER物品
                .unlockedBy("has_ice_ether", has(ModItems.ICE_ETHER.get()))
                .save(pWriter);

// 3. 原始冰以太块（对应第三张图：3x3全放ICE_ETHER物品，合成1个块）
// （匹配原版“9个物品合成1个方块”的逻辑，比如铁块=9个铁锭）
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_ICE_ETHER_BLOCK.get(), 1)
                .pattern("EEE")  // 第1行：全满=ICE_ETHER物品
                .pattern("EEE")  // 第2行：全满=ICE_ETHER物品
                .pattern("EEE")  // 第3行：全满=ICE_ETHER物品
                .define('E', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get())) // 材料：9个ICE_ETHER物品
                .unlockedBy("has_ice_ether", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

    }

    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup)
                    .unlockedBy(getHasName(itemlike), has(itemlike))
                    // 关键修复点：使用动态命名。getItemName(pResult) 会拿到 ice_ether，pRecipeName 是后缀，getItemName(itemlike) 是原料名
                    // 这样就会生成类似：ice_ether_from_smelting_raw_ice_ether.json 这样唯一的文件名
                    .save(pFinishedRecipeConsumer, new ResourceLocation(TutorialMod.MOD_ID, getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike)));
        }
    }
}
