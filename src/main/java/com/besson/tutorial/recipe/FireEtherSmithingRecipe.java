package com.besson.tutorial.recipe;

import com.besson.tutorial.item.ModItems;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 火焰冰以太套的锻造配方。
 * <p>
 * 原版 {@link SmithingTransformRecipe#assemble} 会把底材（冰以太盔甲）的 NBT 原样复制到产物上。
 * 这里重写 assemble 区分两种情况：
 * <ul>
 *     <li>底材未附魔：产物保持原版行为，得到没有附魔的火焰冰以太盔甲；</li>
 *     <li>底材已附魔（例如工作台合成的半满级附魔冰以太套）：把附魔替换为对应部位的满级附魔。</li>
 * </ul>
 */
public class FireEtherSmithingRecipe extends SmithingTransformRecipe {
    private final Ingredient template;
    private final Ingredient base;
    private final Ingredient addition;

    public FireEtherSmithingRecipe(ResourceLocation pId, Ingredient pTemplate, Ingredient pBase, Ingredient pAddition, ItemStack pResult) {
        super(pId, pTemplate, pBase, pAddition, pResult);
        this.template = pTemplate;
        this.base = pBase;
        this.addition = pAddition;
    }

    public Ingredient getTemplateIngredient() {
        return this.template;
    }

    public Ingredient getBaseIngredient() {
        return this.base;
    }

    public Ingredient getAdditionIngredient() {
        return this.addition;
    }

    @Override
    public ItemStack assemble(Container pContainer, RegistryAccess pRegistryAccess) {
        ItemStack baseStack = pContainer.getItem(1);
        ItemStack result = super.assemble(pContainer, pRegistryAccess);
        // 只有底材本身带附魔时才升级为满级附魔；未附魔的冰以太盔甲锻造后就是未附魔的火焰冰以太盔甲
        if (!EnchantmentHelper.getEnchantments(baseStack).isEmpty()) {
            // setEnchantments 会整体替换 Enchantments 标签，底材上的半满级附魔会被满级附魔覆盖
            EnchantmentHelper.setEnchantments(getMaxEnchantments(baseStack.getItem()), result);
        }
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.FIRE_ETHER_SMITHING.get();
    }

    // 原版 1.20.1 对应部位的满级附魔
    public static Map<Enchantment, Integer> getMaxEnchantments(Item pBaseArmor) {
        Map<Enchantment, Integer> map = new LinkedHashMap<>();
        map.put(Enchantments.ALL_DAMAGE_PROTECTION, 4); // 保护 IV
        map.put(Enchantments.UNBREAKING, 3);            // 耐久 III
        map.put(Enchantments.MENDING, 1);               // 经验修补 I
        map.put(Enchantments.THORNS, 3);                // 荆棘 III
        if (pBaseArmor == ModItems.ICE_ETHER_HELMET.get()) {
            map.put(Enchantments.RESPIRATION, 3);       // 水下呼吸 III
            map.put(Enchantments.AQUA_AFFINITY, 1);     // 水下速掘 I
        } else if (pBaseArmor == ModItems.ICE_ETHER_LEGGINGS.get()) {
            map.put(Enchantments.SWIFT_SNEAK, 3);       // 迅捷潜行 III
        } else if (pBaseArmor == ModItems.ICE_ETHER_BOOTS.get()) {
            map.put(Enchantments.FALL_PROTECTION, 4);   // 摔落缓冲 IV
            map.put(Enchantments.DEPTH_STRIDER, 3);     // 深海探索者 III
            map.put(Enchantments.SOUL_SPEED, 3);        // 灵魂疾步 III
        }
        return map;
    }
}
