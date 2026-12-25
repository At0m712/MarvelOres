package atom.marvelores.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab VIBRANIUM_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.VIBRANIUM))
                    .title(Component.translatable("creativemodetab.marvelores.vibranium_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.VIBRANIUM);
                        output.accept(ModItems.RAW_VIBRANIUM);
                        output.accept(ModItems.VIBRANIUM_STICK);
                        output.accept(ModItems.VIBRANIUM_POWDER);
                        output.accept(ModItems.VIBRANIUM_CORE);

                        output.accept(ModItems.MAPLE_STICK);

                        output.accept(ModItems.ADAMANTIUM);
                        output.accept(ModItems.RAW_ADAMANTIUM);


                        output.accept(ModItems.VIBRANIUM_SWORD);
                        output.accept(ModItems.VIBRANIUM_PICKAXE);
                        output.accept(ModItems.VIBRANIUM_SHOVEL);
                        output.accept(ModItems.VIBRANIUM_AXE);
                        output.accept(ModItems.VIBRANIUM_HOE);
                        output.accept(ModItems.VIBRANIUM_SHIELD);
                        output.accept(ModItems.VIBRANIUM_SPEAR);

                        output.accept(ModItems.HAWKEYE_BOW);
                        output.accept(ModItems.EXPLOSIVE_ARROW);

                        output.accept(ModItems.ADAMANTIUM_SWORD);
                        output.accept(ModItems.ADAMANTIUM_PICKAXE);
                        output.accept(ModItems.ADAMANTIUM_SHOVEL);
                        output.accept(ModItems.ADAMANTIUM_AXE);
                        output.accept(ModItems.ADAMANTIUM_HOE);


                        output.accept(ModItems.VIBRANIUM_HELMET);
                        output.accept(ModItems.VIBRANIUM_CHESTPLATE);
                        output.accept(ModItems.VIBRANIUM_LEGGINGS);
                        output.accept(ModItems.VIBRANIUM_BOOTS);

                        output.accept(ModItems.ADAMANTIUM_HELMET);
                        output.accept(ModItems.ADAMANTIUM_CHESTPLATE);
                        output.accept(ModItems.ADAMANTIUM_LEGGINGS);
                        output.accept(ModItems.ADAMANTIUM_BOOTS);

                        output.accept(ModItems.TITANE);
                        output.accept(ModItems.RAW_TITANE);

                        output.accept(ModItems.TITANE_SWORD);
                        output.accept(ModItems.TITANE_PICKAXE);
                        output.accept(ModItems.TITANE_SHOVEL);
                        output.accept(ModItems.TITANE_AXE);
                        output.accept(ModItems.TITANE_HOE);


                        output.accept(ModItems.TITANE_HELMET);
                        output.accept(ModItems.TITANE_CHESTPLATE);
                        output.accept(ModItems.TITANE_LEGGINGS);
                        output.accept(ModItems.TITANE_BOOTS);


                        output.accept(ModItems.URU);
                        output.accept(ModItems.RAW_URU);

                        output.accept(ModItems.URU_SWORD);
                        output.accept(ModItems.URU_PICKAXE);
                        output.accept(ModItems.URU_SHOVEL);
                        output.accept(ModItems.URU_AXE);
                        output.accept(ModItems.URU_HOE);
                        output.accept(ModItems.URU_HAMMER);
                        output.accept(ModItems.URU_DOUBLESWORD);
                        output.accept(ModItems.URU_SPEAR);


                        /* output.accept(ModItems.URU_HELMET);
                        output.accept(ModItems.URU_CHESTPLATE);
                        output.accept(ModItems.URU_LEGGINGS);
                        output.accept(ModItems.URU_BOOTS); */

                        output.accept(ModItems.GOLD_PLATE);

                        output.accept(ModItems.HEARTSHAPEDSOUP);
                        output.accept(ModItems.HEARTSHAPED_PLANT);
                        output.accept(ModItems.HEARTSHAPED_SEEDS);

                        output.accept(ModItems.THANOS_SPAWN_EGG);

                        output.accept(ModItems.THANOS_GAUNTLET);

                        output.accept(ModItems.RED_STONE);
                        output.accept(ModItems.BLUE_STONE);
                        output.accept(ModItems.GREEN_STONE);
                        output.accept(ModItems.YELLOW_STONE);
                        output.accept(ModItems.VIOLET_STONE);
                        output.accept(ModItems.ORANGE_STONE);



                    }).build());

    public static final CreativeModeTab VIBRANIUM_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "vibranium_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.VIBRANIUM_BLOCK))
                    .title(Component.translatable("creativemodetab.marvelores.vibranium_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.VIBRANIUM_BLOCK);
                        output.accept(ModBlocks.RAW_VIBRANIUM_BLOCK);
                        output.accept(ModBlocks.VIBRANIUM_ORE);
                        output.accept(ModBlocks.VIBRANIUM_DEEPSLATE_ORE);
                        output.accept(ModBlocks.CRUSHER);
                        output.accept(ModBlocks.VIBRANIUM_FURNACE);

                        output.accept(ModBlocks.ADAMANTIUM_BLOCK);
                        output.accept(ModBlocks.ADAMANTIUM_ORE);
                        output.accept(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE);
                        output.accept(ModBlocks.ADAMANTIUM_FURNACE);

                        output.accept(ModBlocks.MAPLE_STAIRS);
                        output.accept(ModBlocks.MAPLE_SLAB);
                        output.accept(ModBlocks.MAPLE_BUTTON);
                        output.accept(ModBlocks.MAPLE_PRESSURE_PLATE);
                        output.accept(ModBlocks.MAPLE_FENCE);
                        output.accept(ModBlocks.MAPLE_FENCE_GATE);
                        output.accept(ModBlocks.MAPLE_WALL);
                        output.accept(ModBlocks.MAPLE_DOOR);
                        output.accept(ModBlocks.MAPLE_TRAPDOOR);

                        output.accept(ModBlocks.MAPLE_LOG);
                        output.accept(ModBlocks.MAPLE_WOOD);

                        output.accept(ModBlocks.MAPLE_PLANKS);
                        output.accept(ModBlocks.MAPLE_LEAVES);

                        output.accept(ModBlocks.MAPLE_SAPLING);

                        output.accept(ModBlocks.TITANE_BLOCK);
                        output.accept(ModBlocks.TITANE_ORE);
                        output.accept(ModBlocks.TITANE_DEEPSLATE_ORE);


                        output.accept(ModBlocks.URU_BLOCK);
                        output.accept(ModBlocks.URU_ORE);

                        output.accept(ModBlocks.TITAN_PORTAL);

                    }).build());


    public static void registerModCreativeModeTabs() {
        MarvelOres.LOGGER.info("Registering Creative Mode Tabs for " + MarvelOres.MOD_ID);
    }
}
