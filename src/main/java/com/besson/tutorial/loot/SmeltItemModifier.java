package com.besson.tutorial.loot;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class SmeltItemModifier extends LootModifier {
    public static final Supplier<Codec<SmeltItemModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.create(inst -> codecStart(inst).apply(inst, SmeltItemModifier::new)));

    public SmeltItemModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        // 1. 获取当前挖掘使用的工具
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);

        // 2. 在 Java 中判断：如果工具上有“精准采集”，直接返回原掉落物，不进行烧炼
        if (tool != null && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SILK_TOUCH, tool) > 0) {
            return generatedLoot;
        }

        // 3. 烧炼逻辑
        ObjectArrayList<ItemStack> ret = new ObjectArrayList<>();
        for (ItemStack stack : generatedLoot) {
            context.getLevel().getRecipeManager()
                    .getRecipeFor(RecipeType.SMELTING, new SimpleContainer(stack), context.getLevel())
                    .map(recipe -> recipe.getResultItem(context.getLevel().registryAccess()))
                    .filter(itemStack -> !itemStack.isEmpty())
                    .ifPresentOrElse(smelted -> {
                        ItemStack result = smelted.copy();
                        result.setCount(stack.getCount()); // 支持时运
                        ret.add(result);
                    }, () -> ret.add(stack));
        }
        return ret;
    }

    @Override
    public Codec<? extends LootModifier> codec() {
        return CODEC.get();
    }
}
