package com.besson.tutorial.datagen.worldgen;

import com.besson.tutorial.TutorialMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> ICE_ETHER_ORE_PLACED_KEY = registerKey("ice_ether_ore_placed");
    public static final ResourceKey<PlacedFeature> ANTHRACITE_ORE_PLACED_KEY = registerKey("anthracite_ore_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        // 1. 冰以太矿石的放置逻辑
        // 变量名改成了 iceEtherHolder
        Holder<ConfiguredFeature<?, ?>> iceEtherHolder = configuredFeatures.getOrThrow(ModConfiguredFeatures.ICE_ETHER_ORE_KEY);
        register(context, ICE_ETHER_ORE_PLACED_KEY, iceEtherHolder, List.of(
                CountPlacement.of(20),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(128)),
                BiomeFilter.biome()
        ));

        // 2. 无烟煤矿石的放置逻辑
        // 变量名改成了 anthraciteHolder，避免与上面冲突
        Holder<ConfiguredFeature<?, ?>> anthraciteHolder = configuredFeatures.getOrThrow(ModConfiguredFeatures.ANTHRACITE_ORE_KEY);
        register(context, ANTHRACITE_ORE_PLACED_KEY, anthraciteHolder, List.of(
                CountPlacement.of(20), // 煤矿级别频率
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(128)),
                BiomeFilter.biome()
        ));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name));
    }

    private static void register(BootstapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
