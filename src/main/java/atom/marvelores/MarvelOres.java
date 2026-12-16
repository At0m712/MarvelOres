package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.ModBlockEntities;
import atom.marvelores.creativemodetab.ModCreativeModeTabs;
import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.item.ModItems;
import atom.marvelores.recipe.ModRecipes;
import atom.marvelores.util.HammerUsageEvent;
import atom.marvelores.worldgen.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MarvelOres implements ModInitializer {
	public static final String MOD_ID = "marvelores";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModWorldGeneration.generateModWorldGen();

		ModBlockEntities.registerBlockEntities();

		ModMenuTypes.registerModMenuTypes();
		ModRecipes.registerModRecipes();

		ModEntities.registerModEntities();

		PlayerBlockBreakEvents.BEFORE.register(new HammerUsageEvent());

		FabricDefaultAttributeRegistry.register(ModEntities.THANOS, ThanosEntity.createAttributes());
	}
}
