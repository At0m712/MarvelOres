package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.ModBlockEntities;
import atom.marvelores.creativemodetab.ModCreativeModeTabs;
import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.data.ModDataComponents;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.item.ModArmorMaterials;
import atom.marvelores.item.ModItems;
import atom.marvelores.recipe.ModRecipes;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MarvelOres.MOD_ID)
public class MarvelOres {
    public static final String MOD_ID = "marvelores";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MarvelOres(IEventBus modEventBus) {
        ModArmorMaterials.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModEntities.register(modEventBus);
        ModDataComponents.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.VIBRANIUM);
            event.accept(ModItems.RAW_VIBRANIUM);
            event.accept(ModItems.ADAMANTIUM);
            event.accept(ModItems.RAW_ADAMANTIUM);
        }
    }
}
