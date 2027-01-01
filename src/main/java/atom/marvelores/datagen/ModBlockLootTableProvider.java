package atom.marvelores.datagen;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.custom.HeartshapedCropBlock;
import atom.marvelores.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.VIBRANIUM_BLOCK);
        dropSelf(ModBlocks.RAW_VIBRANIUM_BLOCK);
        dropSelf(ModBlocks.CRUSHER);
        dropSelf(ModBlocks.VIBRANIUM_FURNACE);
        dropSelf(ModBlocks.ADAMANTIUM_FURNACE);
        dropSelf(ModBlocks.ADAMANTIUM_BLOCK);
        dropSelf(ModBlocks.TITANE_BLOCK);
        dropSelf(ModBlocks.URU_BLOCK);

        add(ModBlocks.VIBRANIUM_ORE, createOreDrop(ModBlocks.VIBRANIUM_ORE, ModItems.RAW_VIBRANIUM));
        add(ModBlocks.VIBRANIUM_DEEPSLATE_ORE, createOreDrop(ModBlocks.VIBRANIUM_DEEPSLATE_ORE, ModItems.RAW_VIBRANIUM));

        add(ModBlocks.ADAMANTIUM_ORE, createOreDrop(ModBlocks.ADAMANTIUM_ORE, ModItems.RAW_ADAMANTIUM));
        add(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE, createOreDrop(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE, ModItems.RAW_ADAMANTIUM));

        add(ModBlocks.TITANE_ORE, createOreDrop(ModBlocks.TITANE_ORE, ModItems.RAW_TITANE));
        add(ModBlocks.TITANE_DEEPSLATE_ORE, createOreDrop(ModBlocks.TITANE_DEEPSLATE_ORE, ModItems.RAW_TITANE));

        add(ModBlocks.URU_ORE, createOreDrop(ModBlocks.URU_ORE, ModItems.RAW_URU));

        dropSelf(ModBlocks.MAPLE_LOG);
        dropSelf(ModBlocks.MAPLE_WOOD);
        dropSelf(ModBlocks.MAPLE_PLANKS);
        dropSelf(ModBlocks.MAPLE_SAPLING);
        dropPottedContents(ModBlocks.POTTED_MAPLE_SAPLING);

        dropSelf(ModBlocks.MAPLE_STAIRS);
        add(ModBlocks.MAPLE_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.MAPLE_BUTTON);
        dropSelf(ModBlocks.MAPLE_PRESSURE_PLATE);

        dropSelf(ModBlocks.MAPLE_FENCE);
        dropSelf(ModBlocks.MAPLE_FENCE_GATE);
        dropSelf(ModBlocks.MAPLE_WALL);

        add(ModBlocks.MAPLE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.MAPLE_TRAPDOOR);

        add(ModBlocks.MAPLE_LEAVES, block -> createLeavesDrops(block, ModBlocks.MAPLE_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(ModBlocks.TITAN_PORTAL);

        LootItemBlockStatePropertyCondition.Builder heartshapedCond = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.HEARTSHAPED_CROP)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HeartshapedCropBlock.AGE, HeartshapedCropBlock.MAX_AGE));
        add(ModBlocks.HEARTSHAPED_CROP, createCropDrops(ModBlocks.HEARTSHAPED_CROP, ModItems.HEARTSHAPED_PLANT, ModItems.HEARTSHAPED_SEEDS, heartshapedCond));
    }
}
