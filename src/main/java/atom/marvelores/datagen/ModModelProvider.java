package atom.marvelores.datagen;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.custom.HeartshapedCropBlock;
import atom.marvelores.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.VIBRANIUM_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RAW_VIBRANIUM_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.VIBRANIUM_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.VIBRANIUM_DEEPSLATE_ORE);

        blockModelGenerators.createTrivialCube(ModBlocks.ADAMANTIUM_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.ADAMANTIUM_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE);

        blockModelGenerators.createTrivialCube(ModBlocks.TITANE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.TITANE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.TITANE_DEEPSLATE_ORE);

        blockModelGenerators.createTrivialCube(ModBlocks.URU_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.URU_ORE);

        blockModelGenerators.family(ModBlocks.MAPLE_PLANKS)
                .stairs(ModBlocks.MAPLE_STAIRS)
                .slab(ModBlocks.MAPLE_SLAB)
                .button(ModBlocks.MAPLE_BUTTON)
                .pressurePlate(ModBlocks.MAPLE_PRESSURE_PLATE)
                .fence(ModBlocks.MAPLE_FENCE)
                .fenceGate(ModBlocks.MAPLE_FENCE_GATE)
                .wall(ModBlocks.MAPLE_WALL);

        blockModelGenerators.createDoor(ModBlocks.MAPLE_DOOR);
        blockModelGenerators.createTrapdoor(ModBlocks.MAPLE_TRAPDOOR);

        blockModelGenerators.woodProvider(ModBlocks.MAPLE_LOG).log(ModBlocks.MAPLE_LOG).wood(ModBlocks.MAPLE_WOOD);

        blockModelGenerators.createTrivialBlock(ModBlocks.MAPLE_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createPlant(ModBlocks.MAPLE_SAPLING, ModBlocks.POTTED_MAPLE_SAPLING, BlockModelGenerators.TintState.NOT_TINTED);
        blockModelGenerators.createCropBlock(ModBlocks.HEARTSHAPED_CROP, HeartshapedCropBlock.AGE, 0, 1, 2, 3);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.TITAN_PORTAL);
        blockModelGenerators.delegateItemModel(ModBlocks.TITAN_PORTAL, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "block/titan_portal"));
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_VIBRANIUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_POWDER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_STICK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.EXPLOSIVE_ARROW, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MAPLE_STICK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_ADAMANTIUM, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.TITANE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_TITANE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.URU, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_URU, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.GOLD_PLATE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.HEARTSHAPEDSOUP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HEARTSHAPED_PLANT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.THANOS_SPAWN_EGG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RED_STONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLUE_STONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GREEN_STONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.YELLOW_STONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIOLET_STONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ORANGE_STONE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ADAMANTIUM_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.TITANE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TITANE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TITANE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TITANE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TITANE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.URU_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.URU_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.URU_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.URU_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.VIBRANIUM_HELMET);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.VIBRANIUM_CHESTPLATE);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.VIBRANIUM_LEGGINGS);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.VIBRANIUM_BOOTS);

        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.ADAMANTIUM_HELMET);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.ADAMANTIUM_CHESTPLATE);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.ADAMANTIUM_LEGGINGS);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.ADAMANTIUM_BOOTS);

        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.TITANE_HELMET);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.TITANE_CHESTPLATE);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.TITANE_LEGGINGS);
        itemModelGenerators.generateArmorTrims((ArmorItem) ModItems.TITANE_BOOTS);
    }
}
