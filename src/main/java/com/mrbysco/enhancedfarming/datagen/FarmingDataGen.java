package com.mrbysco.enhancedfarming.datagen;

import com.mrbysco.enhancedfarming.datagen.assets.FarmingLanguageProvider;
import com.mrbysco.enhancedfarming.datagen.assets.FarmingModelProvider;
import com.mrbysco.enhancedfarming.datagen.data.FarmingBiomeModifiers;
import com.mrbysco.enhancedfarming.datagen.data.FarmingBlockTagProvider;
import com.mrbysco.enhancedfarming.datagen.data.FarmingItemTagProvider;
import com.mrbysco.enhancedfarming.datagen.data.FarmingLootModifierProvider;
import com.mrbysco.enhancedfarming.datagen.data.FarmingLootProvider;
import com.mrbysco.enhancedfarming.datagen.data.FarmingRecipeProvider;
import com.mrbysco.enhancedfarming.world.feature.FarmingFeatureConfigs;
import com.mrbysco.enhancedfarming.world.feature.FarmingTreePlacements;
import com.mrbysco.enhancedfarming.world.feature.FarmingVegetation;
import com.mrbysco.enhancedfarming.world.feature.FarmingVegetationPlacements;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class FarmingDataGen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(
				new LootTableProvider.SubProviderEntry(FarmingLootProvider.FarmingBlocks::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(FarmingLootProvider.FarmingRakeDrops::new, LootContextParamSets.GIFT)
		);
		event.recipe(FarmingRecipeProvider::new);
		event.add(Registries.FEATURE, FarmingFeatureConfigs::bootstrap);
		event.add(Registries.FEATURE, FarmingVegetation::bootstrap);
		event.add(Registries.PLACED_FEATURE, FarmingTreePlacements::bootstrap);
		event.add(Registries.PLACED_FEATURE, FarmingVegetationPlacements::bootstrap);
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, FarmingBiomeModifiers::bootstrap);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(FarmingLootModifierProvider::new);
		event.createProvider(FarmingBlockTagProvider::new);
		event.createProvider(FarmingItemTagProvider::new);

		event.createProvider(FarmingLanguageProvider::new);
		event.createProvider(FarmingModelProvider::new);
	}
}
