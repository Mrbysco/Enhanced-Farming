package com.mrbysco.enhancedfarming.datagen.data;

import com.mrbysco.enhancedfarming.EnhancedFarming;
import com.mrbysco.enhancedfarming.init.FarmingRegistry;
import com.mrbysco.enhancedfarming.init.FarmingTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class FarmingBlockTagProvider extends BlockTagsProvider {
	public FarmingBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, EnhancedFarming.MOD_ID);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(FarmingTags.RAKE_BLOCKS).add(
				Blocks.PODZOL.builtInRegistryHolder().key(), Blocks.GRASS_BLOCK.builtInRegistryHolder().key(), Blocks.MYCELIUM.builtInRegistryHolder().key()
		);

		this.tag(BlockTags.CROPS).add(FarmingRegistry.MINT_CROP.key(), FarmingRegistry.NETHER_FLOWER_CROP.key(),
				FarmingRegistry.TOMATO_CROP.key(), FarmingRegistry.CUCUMBER_CROP.key(), FarmingRegistry.AUBERGINE_CROP.key(),
				FarmingRegistry.GRAPE_CROP.key(), FarmingRegistry.PINEAPPLE_CROP.key(), FarmingRegistry.CORN_CROP.key(),
				FarmingRegistry.ONION_CROP.key(), FarmingRegistry.GARLIC_CROP.key(), FarmingRegistry.LETTUCE_CROP.key());
		this.tag(BlockItemTags.SAPLINGS.block()).add(FarmingRegistry.APPLE_SAPLING.key(), FarmingRegistry.LEMON_SAPLING.key(),
				FarmingRegistry.ORANGE_SAPLING.key(), FarmingRegistry.CHERRY_SAPLING.key(), FarmingRegistry.PEAR_SAPLING.key(),
				FarmingRegistry.BANANA_SAPLING.key(), FarmingRegistry.AVOCADO_SAPLING.key(), FarmingRegistry.MANGO_SAPLING.key(),
				FarmingRegistry.OLIVE_SAPLING.key()
		);
		this.tag(BlockTags.LEAVES).add(FarmingRegistry.APPLE_LEAVES.key(), FarmingRegistry.LEMON_LEAVES.key(),
				FarmingRegistry.ORANGE_LEAVES.key(), FarmingRegistry.CHERRY_LEAVES.key(), FarmingRegistry.PEAR_LEAVES.key(),
				FarmingRegistry.BANANA_LEAVES.key(), FarmingRegistry.AVOCADO_LEAVES.key(), FarmingRegistry.MANGO_LEAVES.key(),
				FarmingRegistry.OLIVE_LEAVES.key()
		);


	}
}