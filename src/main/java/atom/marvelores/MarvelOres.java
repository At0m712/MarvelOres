package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.ModBlockEntities;
import atom.marvelores.data.ModDataComponents;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.item.ModItemGroups;
import atom.marvelores.item.ModItems;
import atom.marvelores.item.custom.InfinityStonePowers;
import atom.marvelores.loot.ModLootTableModifiers;
import atom.marvelores.recipe.ModRecipes;
import atom.marvelores.screen.ModScreenHandlers;
import atom.marvelores.util.HammerUsageEvent;
import atom.marvelores.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MarvelOres implements ModInitializer {
	public static final String MOD_ID = "marvelores";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModWorldGeneration.generateModWorldGen();

		ModBlockEntities.registerBlockEntities();
		ModScreenHandlers.registerScreenHandlers();

		ModRecipes.registerRecipes();

		ModEntities.registerModEntities();

		ModDataComponents.registerDataComponents();

		PlayerBlockBreakEvents.BEFORE.register(new HammerUsageEvent());

		ModLootTableModifiers.modifyLootTables();

		FabricDefaultAttributeRegistry.register(ModEntities.THANOS, ThanosEntity.createAttributes());

		ServerTickEvents.END_SERVER_TICK.register(InfinityStonePowers::tick);

		FuelRegistryEvents.BUILD.register((builder, context) -> {
			builder.add(ModItems.VIBRANIUM_POWDER, 2000);
		});


		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MAPLE_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MAPLE_WOOD, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MAPLE_PLANKS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MAPLE_LEAVES, 30, 60);
	}
}
