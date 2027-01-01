       package com.besson.tutorial.datagen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.item.ModItems;
import com.besson.tutorial.recipe.ModRecipeSerializers;
import com.besson.tutorial.tag.ModItemTags;
import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

        // ICE_ETHER 盔甲不再通过工作台合成，改为在锻造台升级获得（见 smithingUpgrade 配方）

        // ===================== FIRE_ETHER 工具配方 =====================
        //镐子配方：2 根木棍 + 2 个红石粉 + 1 个钻石
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_PICKAXE.get())
                .pattern("RDR")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', Ingredient.of(Items.REDSTONE))
                .define('D', Ingredient.of(Items.DIAMOND))
                .define('S', Ingredient.of(Items.STICK))
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(pWriter);
        //斧子配方
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_AXE.get())
                .pattern("KKY")
                .pattern("KLH")
                .pattern("SLS")
                .define('K', Ingredient.of(Items.MAGMA_BLOCK))
                .define('Y', Ingredient.of(Items.LAVA_BUCKET))
                .define('H', Ingredient.of(Items.REDSTONE))
                .define('L', Ingredient.of(Items.BLAZE_ROD))
                .define('S', Ingredient.of(Items.OBSIDIAN))
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(pWriter);
        //锄头配方
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_HOE.get())
                .pattern("KKK")
                .pattern(" L ")
                .pattern(" S ")
                .define('K', Ingredient.of(Items.MAGMA_BLOCK))
                .define('L', Ingredient.of(Items.BLAZE_ROD))
                .define('S', Ingredient.of(Items.OBSIDIAN))
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(pWriter);
        //铲子配方
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_SHOVEL.get())
                .pattern(" K ")
                .pattern(" L ")
                .pattern(" S ")
                .define('K', Ingredient.of(Items.MAGMA_BLOCK))
                .define('L', Ingredient.of(Items.BLAZE_ROD))
                .define('S', Ingredient.of(Items.OBSIDIAN))
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(pWriter);
        //剑：1 根木棍 + 1 个红石粉 + 1 个钻石
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FIRE_ETHER_SWORD.get())
                .pattern("  D")
                .pattern(" R ")
                .pattern("S  ")
                .define('D', Ingredient.of(Items.DIAMOND))
                .define('R', Ingredient.of(Items.REDSTONE))
                .define('S', Ingredient.of(Items.STICK))
                .unlockedBy("has_diamond", has(Items.DIAMOND))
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

// 3. 原始冰以太块（3x3全放 RAW_ICE_ETHER 物品，合成1个块）
// （匹配原版“9个物品合成1个方块”的逻辑，比如铁块=9个铁锭）
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_ICE_ETHER_BLOCK.get(), 1)
                .pattern("EEE")
                .pattern("EEE")
                .pattern("EEE")
                .define('E', Ingredient.of(ModItems.RAW_ICE_ETHER.get()))
                .unlockedBy("has_raw_ice_ether", has(ModItems.RAW_ICE_ETHER.get()))
                .save(pWriter);

        // 原始冰以太块分解回 9 个原始冰以太
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_ICE_ETHER.get(), 9)
                .requires(ModBlocks.RAW_ICE_ETHER_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.RAW_ICE_ETHER_BLOCK.get()), has(ModBlocks.RAW_ICE_ETHER_BLOCK.get()))
                .save(pWriter);

        // ===================== 锻造模板与锻造台升级配方 =====================
        // fire_ether：8 个红石 + 1 个金锭
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FIRE_ETHER.get())
                .pattern("RRR")
                .pattern("RGR")
                .pattern("RRR")
                .define('R', Ingredient.of(Items.REDSTONE))
                .define('G', Ingredient.of(Items.GOLD_INGOT))
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(pWriter);

        // 冰以太升级锻造模板：1 个冰以太块 + 4 个金锭 + 4 个钻石
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ICE_ETHER_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("GDG")
                .pattern("DED")
                .pattern("GDG")
                .define('G', Ingredient.of(Items.GOLD_INGOT))
                .define('D', Ingredient.of(Items.DIAMOND))
                .define('E', Ingredient.of(ModBlocks.ICE_ETHER_BLOCK.get()))
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(pWriter);

        // 火焰冰以太升级锻造模板：模板栏放 ice_ether + 底材放冰以太模板 + 添加 fire_ether
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ICE_ETHER.get()),
                        Ingredient.of(ModItems.ICE_ETHER_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.FIRE_ETHER.get()),
                        RecipeCategory.MISC, ModItems.FIRE_ETHER_UPGRADE_SMITHING_TEMPLATE.get())
                .unlocks("has_fire_ether", has(ModItems.FIRE_ETHER.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "fire_ether_upgrade_smithing_template_smithing"));

        // 铁套 + 钻石 -> 钻石套（不需要模板，模板栏留空）
        smithingUpgrade(pWriter, Ingredient.EMPTY, Items.IRON_HELMET, Items.DIAMOND, Items.DIAMOND_HELMET, "diamond_helmet_from_iron_smithing");
        smithingUpgrade(pWriter, Ingredient.EMPTY, Items.IRON_CHESTPLATE, Items.DIAMOND, Items.DIAMOND_CHESTPLATE, "diamond_chestplate_from_iron_smithing");
        smithingUpgrade(pWriter, Ingredient.EMPTY, Items.IRON_LEGGINGS, Items.DIAMOND, Items.DIAMOND_LEGGINGS, "diamond_leggings_from_iron_smithing");
        smithingUpgrade(pWriter, Ingredient.EMPTY, Items.IRON_BOOTS, Items.DIAMOND, Items.DIAMOND_BOOTS, "diamond_boots_from_iron_smithing");

        // 钻石套 + 冰以太升级模板 + ice_ether -> 冰以太套
        Ingredient iceTemplate = Ingredient.of(ModItems.ICE_ETHER_UPGRADE_SMITHING_TEMPLATE.get());
        smithingUpgrade(pWriter, iceTemplate, Items.DIAMOND_HELMET, ModItems.ICE_ETHER.get(), ModItems.ICE_ETHER_HELMET.get(), "ice_ether_helmet_smithing");
        smithingUpgrade(pWriter, iceTemplate, Items.DIAMOND_CHESTPLATE, ModItems.ICE_ETHER.get(), ModItems.ICE_ETHER_CHESTPLATE.get(), "ice_ether_chestplate_smithing");
        smithingUpgrade(pWriter, iceTemplate, Items.DIAMOND_LEGGINGS, ModItems.ICE_ETHER.get(), ModItems.ICE_ETHER_LEGGINGS.get(), "ice_ether_leggings_smithing");
        smithingUpgrade(pWriter, iceTemplate, Items.DIAMOND_BOOTS, ModItems.ICE_ETHER.get(), ModItems.ICE_ETHER_BOOTS.get(), "ice_ether_boots_smithing");

        // 冰以太套 + 火焰冰以太升级模板 + fire_ether -> 火焰冰以太套（底材已附魔时升级为满级附魔，未附魔则产物也无附魔）
        Ingredient fireTemplate = Ingredient.of(ModItems.FIRE_ETHER_UPGRADE_SMITHING_TEMPLATE.get());
        fireEtherSmithingUpgrade(pWriter, fireTemplate, ModItems.ICE_ETHER_HELMET.get(), ModItems.FIRE_ETHER.get(), ModItems.FIRE_ETHER_HELMET.get(), "fire_ether_helmet_smithing");
        fireEtherSmithingUpgrade(pWriter, fireTemplate, ModItems.ICE_ETHER_CHESTPLATE.get(), ModItems.FIRE_ETHER.get(), ModItems.FIRE_ETHER_CHESTPLATE.get(), "fire_ether_chestplate_smithing");
        fireEtherSmithingUpgrade(pWriter, fireTemplate, ModItems.ICE_ETHER_LEGGINGS.get(), ModItems.FIRE_ETHER.get(), ModItems.FIRE_ETHER_LEGGINGS.get(), "fire_ether_leggings_smithing");
        fireEtherSmithingUpgrade(pWriter, fireTemplate, ModItems.ICE_ETHER_BOOTS.get(), ModItems.FIRE_ETHER.get(), ModItems.FIRE_ETHER_BOOTS.get(), "fire_ether_boots_smithing");

        // ===================== 半满级附魔冰以太套配方 =====================
        // 材料：1 件冰以太盔甲 + 8 个冰以太块（正好填满 3x3 工作台，无序摆放即可）
        // 产物：带半满级附魔的同一件冰以太盔甲（附魔等级 = 原版满级的一半，奇数满级向上取整）
        Map<Enchantment, Integer> helmetEnchants = halfMaxBaseEnchantments();
        helmetEnchants.put(Enchantments.RESPIRATION, 2);   // 满级 III -> II（水下呼吸）
        helmetEnchants.put(Enchantments.AQUA_AFFINITY, 1); // 满级 I  -> I （水下速掘）
        enchantedIceEtherArmor(pWriter, ModItems.ICE_ETHER_HELMET.get(), helmetEnchants, "enchanted_ice_ether_helmet");

        enchantedIceEtherArmor(pWriter, ModItems.ICE_ETHER_CHESTPLATE.get(), halfMaxBaseEnchantments(), "enchanted_ice_ether_chestplate");

        Map<Enchantment, Integer> leggingsEnchants = halfMaxBaseEnchantments();
        leggingsEnchants.put(Enchantments.SWIFT_SNEAK, 2); // 满级 III -> II（迅捷潜行）
        enchantedIceEtherArmor(pWriter, ModItems.ICE_ETHER_LEGGINGS.get(), leggingsEnchants, "enchanted_ice_ether_leggings");

        Map<Enchantment, Integer> bootsEnchants = halfMaxBaseEnchantments();
        bootsEnchants.put(Enchantments.FALL_PROTECTION, 2); // 满级 IV  -> II（摔落缓冲）
        bootsEnchants.put(Enchantments.DEPTH_STRIDER, 2);   // 满级 III -> II（深海探索者）
        bootsEnchants.put(Enchantments.SOUL_SPEED, 2);      // 满级 III -> II（灵魂疾步）
        enchantedIceEtherArmor(pWriter, ModItems.ICE_ETHER_BOOTS.get(), bootsEnchants, "enchanted_ice_ether_boots");

    }

    private static void smithingUpgrade(Consumer<FinishedRecipe> pWriter, Ingredient pTemplate, ItemLike pBase, ItemLike pAddition, Item pResult, String pName) {
        SmithingTransformRecipeBuilder.smithing(pTemplate, Ingredient.of(pBase), Ingredient.of(pAddition), RecipeCategory.COMBAT, pResult)
                .unlocks("has_addition", has(pAddition))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, pName));
    }

    // 火焰冰以太套专用：配方类型改为自定义序列化器，底材已附魔时在 assemble 中把附魔替换为满级附魔
    private static void fireEtherSmithingUpgrade(Consumer<FinishedRecipe> pWriter, Ingredient pTemplate, ItemLike pBase, ItemLike pAddition, Item pResult, String pName) {
        SmithingTransformRecipeBuilder.smithing(pTemplate, Ingredient.of(pBase), Ingredient.of(pAddition), RecipeCategory.COMBAT, pResult)
                .unlocks("has_fire_ether", has(pAddition))
                .save(finished -> pWriter.accept(new FinishedRecipe() {
                    @Override
                    public void serializeRecipeData(JsonObject pJson) {
                        finished.serializeRecipeData(pJson);
                    }

                    @Override
                    public ResourceLocation getId() {
                        return finished.getId();
                    }

                    @Override
                    public RecipeSerializer<?> getType() {
                        return ModRecipeSerializers.FIRE_ETHER_SMITHING.get();
                    }

                    @Nullable
                    @Override
                    public JsonObject serializeAdvancement() {
                        return finished.serializeAdvancement();
                    }

                    @Nullable
                    @Override
                    public ResourceLocation getAdvancementId() {
                        return finished.getAdvancementId();
                    }
                }), ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, pName));
    }

    // 四件套通用的半满级附魔：
    // 保护 IV -> II、耐久 III -> II、经验修补 I -> I、荆棘 III -> II
    private static Map<Enchantment, Integer> halfMaxBaseEnchantments() {
        Map<Enchantment, Integer> map = new LinkedHashMap<>();
        map.put(Enchantments.ALL_DAMAGE_PROTECTION, 2);
        map.put(Enchantments.UNBREAKING, 2);
        map.put(Enchantments.MENDING, 1);
        map.put(Enchantments.THORNS, 2);
        return map;
    }

    // 生成 1 件盔甲 + 8 个冰以太块 -> 带附魔 NBT 的同件盔甲的无序配方（Forge 支持配方结果中的 nbt 字段）
    private static void enchantedIceEtherArmor(Consumer<FinishedRecipe> pWriter, Item pArmor, Map<Enchantment, Integer> pEnchantments, String pName) {
        ItemStack enchanted = new ItemStack(pArmor);
        EnchantmentHelper.setEnchantments(pEnchantments, enchanted);
        CompoundTag tag = enchanted.getTag();
        String nbt = tag == null ? null : tag.toString();

        ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, pArmor)
                .requires(pArmor)
                .requires(ModBlocks.ICE_ETHER_BLOCK.get(), 8)
                .unlockedBy("has_ice_ether_block", has(ModBlocks.ICE_ETHER_BLOCK.get()))
                .save(finished -> pWriter.accept(new FinishedRecipe() {
                    @Override
                    public void serializeRecipeData(JsonObject pJson) {
                        finished.serializeRecipeData(pJson);
                        if (nbt != null) {
                            pJson.getAsJsonObject("result").addProperty("nbt", nbt);
                        }
                    }

                    @Override
                    public ResourceLocation getId() {
                        return finished.getId();
                    }

                    @Override
                    public RecipeSerializer<?> getType() {
                        return finished.getType();
                    }

                    @Nullable
                    @Override
                    public JsonObject serializeAdvancement() {
                        return finished.serializeAdvancement();
                    }

                    @Nullable
                    @Override
                    public ResourceLocation getAdvancementId() {
                        return finished.getAdvancementId();
                    }
                }), ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, pName));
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
                    .save(pFinishedRecipeConsumer, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike)));
        }
    }
}
