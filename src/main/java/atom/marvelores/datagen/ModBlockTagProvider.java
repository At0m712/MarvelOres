package atom.marvelores.datagen;

import atom.marvelores.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.VIBRANIUM_BLOCK)
                .add(ModBlocks.RAW_VIBRANIUM_BLOCK)
                .add(ModBlocks.VIBRANIUM_ORE)
                .add(ModBlocks.VIBRANIUM_DEEPSLATE_ORE)
                .add(ModBlocks.CRUSHER)
                .add(ModBlocks.VIBRANIUM_FURNACE)
                .add(ModBlocks.ADAMANTIUM_FURNACE)
                .add(ModBlocks.ADAMANTIUM_BLOCK)
                .add(ModBlocks.ADAMANTIUM_ORE)
                .add(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE)
                .add(ModBlocks.TITANE_BLOCK)
                .add(ModBlocks.TITANE_ORE)
                .add(ModBlocks.TITANE_DEEPSLATE_ORE)
                .add(ModBlocks.URU_BLOCK)
                .add(ModBlocks.URU_ORE)
                .add(ModBlocks.TITAN_PORTAL);

        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.MAPLE_FENCE)
                .add(ModBlocks.MAPLE_FENCE_GATE)
                .add(ModBlocks.MAPLE_BUTTON)
                .add(ModBlocks.MAPLE_PRESSURE_PLATE)
                .add(ModBlocks.MAPLE_SLAB)
                .add(ModBlocks.MAPLE_STAIRS)
                .add(ModBlocks.MAPLE_PLANKS)
                .add(ModBlocks.MAPLE_DOOR)
                .add(ModBlocks.MAPLE_WALL)
                .add(ModBlocks.MAPLE_TRAPDOOR)
                .add(ModBlocks.MAPLE_LOG)
                .add(ModBlocks.MAPLE_WOOD);

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.VIBRANIUM_BLOCK)
                .add(ModBlocks.RAW_VIBRANIUM_BLOCK)
                .add(ModBlocks.VIBRANIUM_ORE)
                .add(ModBlocks.VIBRANIUM_DEEPSLATE_ORE)
                .add(ModBlocks.CRUSHER)
                .add(ModBlocks.VIBRANIUM_FURNACE)
                .add(ModBlocks.ADAMANTIUM_FURNACE)
                .add(ModBlocks.ADAMANTIUM_BLOCK)
                .add(ModBlocks.ADAMANTIUM_ORE)
                .add(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE)
                .add(ModBlocks.TITANE_BLOCK)
                .add(ModBlocks.TITANE_ORE)
                .add(ModBlocks.TITANE_DEEPSLATE_ORE)
                .add(ModBlocks.URU_BLOCK)
                .add(ModBlocks.URU_ORE)
                .add(ModBlocks.TITAN_PORTAL);

        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.MAPLE_LOG)
                .add(ModBlocks.MAPLE_WOOD);

        getOrCreateTagBuilder(BlockTags.FENCES).add(ModBlocks.MAPLE_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES).add(ModBlocks.MAPLE_FENCE_GATE);
        getOrCreateTagBuilder(BlockTags.WALLS).add(ModBlocks.MAPLE_WALL);
    }
}
