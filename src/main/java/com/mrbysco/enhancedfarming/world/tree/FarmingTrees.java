package com.mrbysco.enhancedfarming.world.tree;

import com.mrbysco.enhancedfarming.world.feature.FarmingFeatureConfigs;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

public class FarmingTrees {

	public static final TreeGrower APPLE = new TreeGrower(
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.APPLE, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_APPLE, 1)),
			WeightedList.of(),
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.APPLE_BEES_005, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_APPLE_BEES_005, 1)),
			FarmingFeatureConfigs.APPLE
	);

	public static final TreeGrower AVOCADO = new TreeGrower(
			WeightedList.of(FarmingFeatureConfigs.AVOCADO),
			WeightedList.of(),
			WeightedList.of(),
			FarmingFeatureConfigs.AVOCADO
	);

	public static final TreeGrower BANANA = new TreeGrower(
			WeightedList.of(FarmingFeatureConfigs.BANANA),
			WeightedList.of(),
			WeightedList.of(),
			FarmingFeatureConfigs.BANANA
	);

	public static final TreeGrower CHERRY = new TreeGrower(
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.CHERRY, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_CHERRY, 1)),
			WeightedList.of(),
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.CHERRY_BEES_005, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_CHERRY_BEES_005, 1)),
			FarmingFeatureConfigs.CHERRY
	);

	public static final TreeGrower LEMON = new TreeGrower(
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.LEMON, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_LEMON, 1)),
			WeightedList.of(),
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.LEMON_BEES_005, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_LEMON_BEES_005, 1)),
			FarmingFeatureConfigs.LEMON
	);

	public static final TreeGrower MANGO = new TreeGrower(
			WeightedList.of(FarmingFeatureConfigs.MANGO),
			WeightedList.of(),
			WeightedList.of(),
			FarmingFeatureConfigs.MANGO
	);

	public static final TreeGrower OLIVE = new TreeGrower(
			WeightedList.of(),
			WeightedList.of(FarmingFeatureConfigs.OLIVE),
			WeightedList.of(),
			FarmingFeatureConfigs.OLIVE
	);


	public static final TreeGrower ORANGE = new TreeGrower(
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.ORANGE, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_ORANGE, 1)),
			WeightedList.of(),
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.ORANGE_BEES_005, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_ORANGE_BEES_005, 1)),
			FarmingFeatureConfigs.ORANGE
	);

	public static final TreeGrower PEAR = new TreeGrower(
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.PEAR, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_PEAR, 1)),
			WeightedList.of(),
			WeightedList.of(new Weighted<>(FarmingFeatureConfigs.PEAR_BEES_005, 9), new Weighted<>(FarmingFeatureConfigs.FANCY_PEAR_BEES_005, 1)),
			FarmingFeatureConfigs.PEAR
	);
}
