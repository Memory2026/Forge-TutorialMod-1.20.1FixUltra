package com.besson.tutorial.datagen.worldgen;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_ETHER_ORE_KEY = registerKey("ice_ether_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANTHRACITE_ORE_KEY = registerKey("anthracite_ore");

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        // 1. 只定义一次替换规则 (RuleTest 是 TagMatchTest 的父类)
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);

        // 2. 注册冰以太矿石 (配置 Target)
        List<OreConfiguration.TargetBlockState> iceEtherTarget = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.ICE_ETHER_ORE.get().defaultBlockState())
        );
        register(context, ICE_ETHER_ORE_KEY, Feature.ORE, new OreConfiguration(iceEtherTarget, 9, 0.0f));

        // 3. 注册无烟煤矿石 (配置 Target)
        // 注意：这里直接使用上面定义好的 stoneReplaceables，不要再写 RuleTest 了
        List<OreConfiguration.TargetBlockState> anthraciteTarget = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.ANTHRACITE_ORE.get().defaultBlockState())
        );
        register(context, ANTHRACITE_ORE_KEY, Feature.ORE, new OreConfiguration(anthraciteTarget, 17));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name));
    }

    private static <FC extends net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration, F extends Feature<FC>> void register(BootstapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
