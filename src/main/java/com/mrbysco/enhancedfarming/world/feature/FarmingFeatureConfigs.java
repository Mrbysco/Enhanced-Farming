package com.mrbysco.enhancedfarming.world.feature;

import com.mrbysco.enhancedfarming.EnhancedFarming;
import com.mrbysco.enhancedfarming.block.crops.NetherFlowerBlock;
import com.mrbysco.enhancedfarming.init.FarmingRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

import java.util.List;
import java.util.OptionalInt;

public class FarmingFeatureConfigs {

	public static final ResourceKey<Feature> APPLE = createKey("apple");
	public static final ResourceKey<Feature> APPLE_BEES_0002 = createKey("apple_bees_0002");
	public static final ResourceKey<Feature> APPLE_BEES_002 = createKey("apple_bees_002");
	public static final ResourceKey<Feature> APPLE_BEES_005 = createKey("apple_bees_005");
	public static final ResourceKey<Feature> FANCY_APPLE = createKey("fancy_apple");
	public static final ResourceKey<Feature> FANCY_APPLE_BEES_0002 = createKey("fancy_apple_bees_0002");
	public static final ResourceKey<Feature> FANCY_APPLE_BEES_002 = createKey("fancy_apple_bees_002");
	public static final ResourceKey<Feature> FANCY_APPLE_BEES_005 = createKey("fancy_apple_bees_005");

	public static final ResourceKey<Feature> LEMON = createKey("lemon");
	public static final ResourceKey<Feature> LEMON_BEES_0002 = createKey("lemon_bees_0002");
	public static final ResourceKey<Feature> LEMON_BEES_002 = createKey("lemon_bees_002");
	public static final ResourceKey<Feature> LEMON_BEES_005 = createKey("lemon_bees_005");
	public static final ResourceKey<Feature> FANCY_LEMON = createKey("fancy_lemon");
	public static final ResourceKey<Feature> FANCY_LEMON_BEES_0002 = createKey("fancy_lemon_bees_0002");
	public static final ResourceKey<Feature> FANCY_LEMON_BEES_002 = createKey("fancy_lemon_bees_002");
	public static final ResourceKey<Feature> FANCY_LEMON_BEES_005 = createKey("fancy_lemon_bees_005");

	public static final ResourceKey<Feature> ORANGE = createKey("orange");
	public static final ResourceKey<Feature> ORANGE_BEES_0002 = createKey("orange_bees_0002");
	public static final ResourceKey<Feature> ORANGE_BEES_002 = createKey("orange_bees_002");
	public static final ResourceKey<Feature> ORANGE_BEES_005 = createKey("orange_bees_005");
	public static final ResourceKey<Feature> FANCY_ORANGE = createKey("fancy_orange");
	public static final ResourceKey<Feature> FANCY_ORANGE_BEES_0002 = createKey("fancy_orange_bees_0002");
	public static final ResourceKey<Feature> FANCY_ORANGE_BEES_002 = createKey("fancy_orange_bees_002");
	public static final ResourceKey<Feature> FANCY_ORANGE_BEES_005 = createKey("fancy_orange_bees_005");

	public static final ResourceKey<Feature> CHERRY = createKey("cherry");
	public static final ResourceKey<Feature> CHERRY_BEES_0002 = createKey("cherry_bees_0002");
	public static final ResourceKey<Feature> CHERRY_BEES_002 = createKey("cherry_bees_002");
	public static final ResourceKey<Feature> CHERRY_BEES_005 = createKey("cherry_bees_005");
	public static final ResourceKey<Feature> FANCY_CHERRY = createKey("fancy_cherry");
	public static final ResourceKey<Feature> FANCY_CHERRY_BEES_0002 = createKey("fancy_cherry_bees_0002");
	public static final ResourceKey<Feature> FANCY_CHERRY_BEES_002 = createKey("fancy_cherry_bees_002");
	public static final ResourceKey<Feature> FANCY_CHERRY_BEES_005 = createKey("fancy_cherry_bees_005");

	public static final ResourceKey<Feature> PEAR = createKey("pear");
	public static final ResourceKey<Feature> PEAR_BEES_0002 = createKey("pear_bees_0002");
	public static final ResourceKey<Feature> PEAR_BEES_002 = createKey("pear_bees_002");
	public static final ResourceKey<Feature> PEAR_BEES_005 = createKey("pear_bees_005");
	public static final ResourceKey<Feature> FANCY_PEAR = createKey("fancy_pear");
	public static final ResourceKey<Feature> FANCY_PEAR_BEES_0002 = createKey("fancy_pear_bees_0002");
	public static final ResourceKey<Feature> FANCY_PEAR_BEES_002 = createKey("fancy_pear_bees_002");
	public static final ResourceKey<Feature> FANCY_PEAR_BEES_005 = createKey("fancy_pear_bees_005");

	public static final ResourceKey<Feature> BANANA = createKey("banana");
	public static final ResourceKey<Feature> AVOCADO = createKey("avocado");
	public static final ResourceKey<Feature> MANGO = createKey("mango");
	public static final ResourceKey<Feature> OLIVE = createKey("olive");

	public static final ResourceKey<Feature> PATCH_NETHER_FLOWER = createKey("patch_nether_flower");

	public static ResourceKey<Feature> createKey(String name) {
		return ResourceKey.create(Registries.FEATURE, EnhancedFarming.modLoc(name));
	}

	private static TreeFeature.Builder getApple(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(
				BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0),
				BlockStateProvider.of(States.APPLE_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider
		)).ignoreVines();
	}

	private static TreeFeature.Builder getFancyApple(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(
				BlockStateProvider.of(States.OAK_LOG), new FancyTrunkPlacer(3, 11, 0),
				BlockStateProvider.of(States.APPLE_LEAVES),
				new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
				new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getLemon(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(
				BlockStateProvider.of(States.OAK_LOG), new StraightTrunkPlacer(4, 2, 0),
				BlockStateProvider.of(States.LEMON_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getFancyLemon(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.of(States.LEMON_LEAVES),
				new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
				new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getOrange(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(States.ORANGE_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getFancyOrange(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.of(States.ORANGE_LEAVES),
				new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
				new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getCherry(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(States.CHERRY_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getFancyCherry(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.of(States.CHERRY_LEAVES),
				new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
				new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getPear(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(States.PEAR_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getFancyPear(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.of(States.PEAR_LEAVES),
				new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
				new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getBanana(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.JUNGLE_LOG),
				new StraightTrunkPlacer(4, 8, 0), BlockStateProvider.of(States.BANANA_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getAvocado(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(States.AVOCADO_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getMango(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.OAK_LOG),
				new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.of(States.MANGO_LEAVES),
				new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider)).ignoreVines();
	}

	private static TreeFeature.Builder getOlive(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(States.ACACIA_LOG),
				new ForkingTrunkPlacer(5, 2, 2), BlockStateProvider.of(States.OLIVE_LEAVES),
				new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
				new TwoLayersFeatureSize(1, 0, 2),
				belowTrunkProvider)).ignoreVines();
	}

	public static final class States {
		private static final BlockState ACACIA_LOG = Blocks.ACACIA_LOG.defaultBlockState();
		private static final BlockState JUNGLE_LOG = Blocks.JUNGLE_LOG.defaultBlockState();
		private static final BlockState OAK_LOG = Blocks.OAK_LOG.defaultBlockState();

		private static final BlockState APPLE_SAPLING = FarmingRegistry.APPLE_SAPLING.get().defaultBlockState();
		private static final BlockState LEMON_SAPLING = FarmingRegistry.LEMON_SAPLING.get().defaultBlockState();
		private static final BlockState ORANGE_SAPLING = FarmingRegistry.ORANGE_SAPLING.get().defaultBlockState();
		private static final BlockState CHERRY_SAPLING = FarmingRegistry.CHERRY_SAPLING.get().defaultBlockState();
		private static final BlockState PEAR_SAPLING = FarmingRegistry.PEAR_SAPLING.get().defaultBlockState();
		private static final BlockState BANANA_SAPLING = FarmingRegistry.BANANA_SAPLING.get().defaultBlockState();
		private static final BlockState AVOCADO_SAPLING = FarmingRegistry.AVOCADO_SAPLING.get().defaultBlockState();
		private static final BlockState MANGO_SAPLING = FarmingRegistry.MANGO_SAPLING.get().defaultBlockState();
		private static final BlockState OLIVE_SAPLING = FarmingRegistry.OLIVE_SAPLING.get().defaultBlockState();

		private static final BlockState APPLE_LEAVES = FarmingRegistry.APPLE_LEAVES.get().defaultBlockState();
		private static final BlockState LEMON_LEAVES = FarmingRegistry.LEMON_LEAVES.get().defaultBlockState();
		private static final BlockState ORANGE_LEAVES = FarmingRegistry.ORANGE_LEAVES.get().defaultBlockState();
		private static final BlockState CHERRY_LEAVES = FarmingRegistry.CHERRY_LEAVES.get().defaultBlockState();
		private static final BlockState PEAR_LEAVES = FarmingRegistry.PEAR_LEAVES.get().defaultBlockState();
		private static final BlockState BANANA_LEAVES = FarmingRegistry.BANANA_LEAVES.get().defaultBlockState();
		private static final BlockState AVOCADO_LEAVES = FarmingRegistry.AVOCADO_LEAVES.get().defaultBlockState();
		private static final BlockState MANGO_LEAVES = FarmingRegistry.MANGO_LEAVES.get().defaultBlockState();
		private static final BlockState OLIVE_LEAVES = FarmingRegistry.OLIVE_LEAVES.get().defaultBlockState();

		private static final BlockState SOUL_SAND = Blocks.SOUL_SAND.defaultBlockState();
		private static final BlockState NETHER_FLOWER_CROP = FarmingRegistry.NETHER_FLOWER_CROP.get().defaultBlockState().setValue(NetherFlowerBlock.AGE, Integer.valueOf(5));
	}

	public static void bootstrap(BootstrapContext<Feature> context) {
		HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
		HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
		HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
		Holder<BlockStateProvider> belowTrunkProvider = blockStateProviders.getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE);

		BeehiveDecorator BEEHIVE_0002 = new BeehiveDecorator(0.002F);
		BeehiveDecorator BEEHIVE_002 = new BeehiveDecorator(0.02F);
		BeehiveDecorator BEEHIVE_005 = new BeehiveDecorator(0.05F);

		context.register(APPLE, getApple(belowTrunkProvider).build());
		context.register(APPLE_BEES_0002, getApple(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(APPLE_BEES_002, getApple(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(APPLE_BEES_005, getApple(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(FANCY_APPLE, getFancyApple(belowTrunkProvider).build());
		context.register(FANCY_APPLE_BEES_0002, getFancyApple(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(FANCY_APPLE_BEES_002, getFancyApple(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(FANCY_APPLE_BEES_005, getFancyApple(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());

		context.register(LEMON, getLemon(belowTrunkProvider).build());
		context.register(LEMON_BEES_0002, getLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(LEMON_BEES_002, getLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(LEMON_BEES_005, getLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(FANCY_LEMON, getFancyLemon(belowTrunkProvider).build());
		context.register(FANCY_LEMON_BEES_0002, getFancyLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(FANCY_LEMON_BEES_002, getFancyLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(FANCY_LEMON_BEES_005, getFancyLemon(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());

		context.register(ORANGE, getOrange(belowTrunkProvider).build());
		context.register(ORANGE_BEES_0002, getOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(ORANGE_BEES_002, getOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(ORANGE_BEES_005, getOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(FANCY_ORANGE, getFancyOrange(belowTrunkProvider).build());
		context.register(FANCY_ORANGE_BEES_0002, getFancyOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(FANCY_ORANGE_BEES_002, getFancyOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(FANCY_ORANGE_BEES_005, getFancyOrange(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());

		context.register(CHERRY, getCherry(belowTrunkProvider).build());
		context.register(CHERRY_BEES_0002, getCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(CHERRY_BEES_002, getCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(CHERRY_BEES_005, getCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(FANCY_CHERRY, getFancyCherry(belowTrunkProvider).build());
		context.register(FANCY_CHERRY_BEES_0002, getFancyCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(FANCY_CHERRY_BEES_002, getFancyCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(FANCY_CHERRY_BEES_005, getFancyCherry(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());

		context.register(PEAR, getPear(belowTrunkProvider).build());
		context.register(PEAR_BEES_0002, getPear(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(PEAR_BEES_002, getPear(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(PEAR_BEES_005, getPear(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(FANCY_PEAR, getFancyPear(belowTrunkProvider).build());
		context.register(FANCY_PEAR_BEES_0002, getFancyPear(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(FANCY_PEAR_BEES_002, getFancyPear(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(FANCY_PEAR_BEES_005, getFancyPear(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());

		context.register(BANANA, getBanana(belowTrunkProvider).build());
		context.register(AVOCADO, getAvocado(belowTrunkProvider).build());
		context.register(MANGO, getMango(belowTrunkProvider).build());
		context.register(OLIVE, getOlive(belowTrunkProvider).build());

		context.register(PATCH_NETHER_FLOWER,
				new SimpleBlockFeature(BlockStateProvider.of(States.NETHER_FLOWER_CROP))); //TODO: Check nether flower

	}
}
