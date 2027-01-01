package atom.marvelores.creativemodetab;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarvelOres.MOD_ID);

    public static final RegistryObject<CreativeModeTab> VIBRANIUM_ITEM_TAB = CREATIVE_MODE_TABS.register("_items",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.VIBRANIUM.get()))
                    .title(Component.translatable("creativemodetab.marvelores.vibranium_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.VIBRANIUM.get());
                        output.accept(ModItems.RAW_VIBRANIUM.get());
                        output.accept(ModItems.VIBRANIUM_STICK.get());
                        output.accept(ModItems.VIBRANIUM_POWDER.get());
                        output.accept(ModItems.VIBRANIUM_CORE.get());

                        output.accept(ModItems.MAPLE_STICK.get());

                        output.accept(ModItems.ADAMANTIUM.get());
                        output.accept(ModItems.RAW_ADAMANTIUM.get());

                        output.accept(ModItems.VIBRANIUM_SWORD.get());
                        output.accept(ModItems.VIBRANIUM_PICKAXE.get());
                        output.accept(ModItems.VIBRANIUM_SHOVEL.get());
                        output.accept(ModItems.VIBRANIUM_AXE.get());
                        output.accept(ModItems.VIBRANIUM_HOE.get());
                        output.accept(ModItems.VIBRANIUM_SHIELD.get());

                        output.accept(ModItems.HAWKEYE_BOW.get());
                        output.accept(ModItems.EXPLOSIVE_ARROW.get());

                        output.accept(ModItems.ADAMANTIUM_SWORD.get());
                        output.accept(ModItems.ADAMANTIUM_PICKAXE.get());
                        output.accept(ModItems.ADAMANTIUM_SHOVEL.get());
                        output.accept(ModItems.ADAMANTIUM_AXE.get());
                        output.accept(ModItems.ADAMANTIUM_HOE.get());

                        output.accept(ModItems.VIBRANIUM_HELMET.get());
                        output.accept(ModItems.VIBRANIUM_CHESTPLATE.get());
                        output.accept(ModItems.VIBRANIUM_LEGGINGS.get());
                        output.accept(ModItems.VIBRANIUM_BOOTS.get());

                        output.accept(ModItems.ADAMANTIUM_HELMET.get());
                        output.accept(ModItems.ADAMANTIUM_CHESTPLATE.get());
                        output.accept(ModItems.ADAMANTIUM_LEGGINGS.get());
                        output.accept(ModItems.ADAMANTIUM_BOOTS.get());

                        output.accept(ModItems.TITANE.get());
                        output.accept(ModItems.RAW_TITANE.get());

                        output.accept(ModItems.TITANE_SWORD.get());
                        output.accept(ModItems.TITANE_PICKAXE.get());
                        output.accept(ModItems.TITANE_SHOVEL.get());
                        output.accept(ModItems.TITANE_AXE.get());
                        output.accept(ModItems.TITANE_HOE.get());

                        output.accept(ModItems.TITANE_HELMET.get());
                        output.accept(ModItems.TITANE_CHESTPLATE.get());
                        output.accept(ModItems.TITANE_LEGGINGS.get());
                        output.accept(ModItems.TITANE_BOOTS.get());

                        output.accept(ModItems.URU.get());
                        output.accept(ModItems.RAW_URU.get());

                        output.accept(ModItems.URU_SWORD.get());
                        output.accept(ModItems.URU_PICKAXE.get());
                        output.accept(ModItems.URU_SHOVEL.get());
                        output.accept(ModItems.URU_AXE.get());
                        output.accept(ModItems.URU_HOE.get());
                        output.accept(ModItems.URU_HAMMER.get());
                        output.accept(ModItems.URU_DOUBLESWORD.get());

                        output.accept(ModItems.GOLD_PLATE.get());
                        output.accept(ModItems.HEARTSHAPEDSOUP.get());
                        output.accept(ModItems.HEARTSHAPED_PLANT.get());
                        output.accept(ModItems.HEARTSHAPED_SEEDS.get());
                        output.accept(ModItems.THANOS_SPAWN_EGG.get());
                        output.accept(ModItems.THANOS_GAUNTLET.get());
                        output.accept(ModItems.BLUE_STONE.get());
                        output.accept(ModItems.GREEN_STONE.get());
                        output.accept(ModItems.ORANGE_STONE.get());
                        output.accept(ModItems.RED_STONE.get());
                        output.accept(ModItems.VIOLET_STONE.get());
                        output.accept(ModItems.YELLOW_STONE.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> VIBRANIUM_BLOCK_TAB = CREATIVE_MODE_TABS.register("vibranium_blocks",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.VIBRANIUM_BLOCK.get()))
                    .title(Component.translatable("creativemodetab.marvelores.vibranium_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.VIBRANIUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_VIBRANIUM_BLOCK.get());
                        output.accept(ModBlocks.VIBRANIUM_ORE.get());
                        output.accept(ModBlocks.VIBRANIUM_DEEPSLATE_ORE.get());
                        output.accept(ModBlocks.CRUSHER.get());
                        output.accept(ModBlocks.VIBRANIUM_FURNACE.get());

                        output.accept(ModBlocks.ADAMANTIUM_BLOCK.get());
                        output.accept(ModBlocks.ADAMANTIUM_ORE.get());
                        output.accept(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE.get());
                        output.accept(ModBlocks.ADAMANTIUM_FURNACE.get());

                        output.accept(ModBlocks.MAPLE_STAIRS.get());
                        output.accept(ModBlocks.MAPLE_SLAB.get());
                        output.accept(ModBlocks.MAPLE_BUTTON.get());
                        output.accept(ModBlocks.MAPLE_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.MAPLE_FENCE.get());
                        output.accept(ModBlocks.MAPLE_FENCE_GATE.get());
                        output.accept(ModBlocks.MAPLE_WALL.get());
                        output.accept(ModBlocks.MAPLE_DOOR.get());
                        output.accept(ModBlocks.MAPLE_TRAPDOOR.get());

                        output.accept(ModBlocks.MAPLE_LOG.get());
                        output.accept(ModBlocks.MAPLE_WOOD.get());

                        output.accept(ModBlocks.MAPLE_PLANKS.get());
                        output.accept(ModBlocks.MAPLE_LEAVES.get());

                        output.accept(ModBlocks.MAPLE_SAPLING.get());

                        output.accept(ModBlocks.TITANE_BLOCK.get());
                        output.accept(ModBlocks.TITANE_ORE.get());
                        output.accept(ModBlocks.TITANE_DEEPSLATE_ORE.get());

                        output.accept(ModBlocks.URU_BLOCK.get());
                        output.accept(ModBlocks.URU_ORE.get());
                        output.accept(ModBlocks.TITAN_PORTAL.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
