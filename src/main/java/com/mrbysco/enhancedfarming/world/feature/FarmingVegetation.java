package com.mrbysco.enhancedfarming.world.feature;

import com.mrbysco.enhancedfarming.EnhancedFarming;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public class FarmingVegetation {

	public static final ResourceKey<Feature> APPLE_FRUIT_VEGETATION = createKey("apple_fruit_vegetation");
	public static final ResourceKey<Feature> LEMON_FRUIT_VEGETATION = createKey("lemon_fruit_vegetation");
	public static final ResourceKey<Feature> ORANGE_FRUIT_VEGETATION = createKey("orange_fruit_vegetation");
	public static final ResourceKey<Feature> CHERRY_FRUIT_VEGETATION = createKey("cherry_fruit_vegetation");
	public static final ResourceKey<Feature> PEAR_FRUIT_VEGETATION = createKey("pear_fruit_vegetation");

	public static ResourceKey<Feature> createKey(String name) {
		return ResourceKey.create(Registries.FEATURE, EnhancedFarming.modLoc(name));
	}

	public static void bootstrap(BootstrapContext<Feature> context) {
		HolderGetter<PlacedFeature> placedHolderGetter = context.lookup(Registries.PLACED_FEATURE);
		context.register(APPLE_FRUIT_VEGETATION,
				new RandomSelectorFeature(List.of(
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.APPLE_BEES_002), 0.2F),
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.FANCY_APPLE_BEES_002), 0.1F)),
						placedHolderGetter.getOrThrow(FarmingTreePlacements.APPLE_BEES_002)));
		context.register(LEMON_FRUIT_VEGETATION,
				new RandomSelectorFeature(List.of(
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.LEMON_BEES_002), 0.2F),
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.FANCY_LEMON_BEES_002), 0.1F)),
						placedHolderGetter.getOrThrow(FarmingTreePlacements.LEMON_BEES_002)));
		context.register(ORANGE_FRUIT_VEGETATION,
				new RandomSelectorFeature(List.of(
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.ORANGE_BEES_002), 0.2F),
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.FANCY_ORANGE_BEES_002), 0.1F)),
						placedHolderGetter.getOrThrow(FarmingTreePlacements.ORANGE_BEES_002)));
		context.register(CHERRY_FRUIT_VEGETATION,
				new RandomSelectorFeature(List.of(
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.CHERRY_BEES_002), 0.2F),
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.FANCY_CHERRY_BEES_002), 0.1F)),
						placedHolderGetter.getOrThrow(FarmingTreePlacements.CHERRY_BEES_002)));
		context.register(PEAR_FRUIT_VEGETATION,
				new RandomSelectorFeature(List.of(
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.PEAR_BEES_002), 0.2F),
						new WeightedPlacedFeature(placedHolderGetter.getOrThrow(FarmingTreePlacements.FANCY_PEAR_BEES_002), 0.1F)),
						placedHolderGetter.getOrThrow(FarmingTreePlacements.PEAR_BEES_002)));
	}
}
