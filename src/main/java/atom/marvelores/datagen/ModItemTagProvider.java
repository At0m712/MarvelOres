package atom.marvelores.datagen;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.item.ModItems;
import atom.marvelores.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.VIBRANIUM_SWORD)
                .add(ModItems.ADAMANTIUM_SWORD)
                .add(ModItems.TITANE_SWORD)
                .add(ModItems.URU_SWORD)
                .add(ModItems.URU_DOUBLESWORD);

        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.VIBRANIUM_PICKAXE)
                .add(ModItems.ADAMANTIUM_PICKAXE)
                .add(ModItems.TITANE_PICKAXE)
                .add(ModItems.URU_PICKAXE)
                .add(ModItems.URU_HAMMER);

        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.VIBRANIUM_SHOVEL)
                .add(ModItems.ADAMANTIUM_SHOVEL)
                .add(ModItems.TITANE_SHOVEL)
                .add(ModItems.URU_SHOVEL);

        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.VIBRANIUM_AXE)
                .add(ModItems.ADAMANTIUM_AXE)
                .add(ModItems.TITANE_AXE)
                .add(ModItems.URU_AXE);

        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.VIBRANIUM_HOE)
                .add(ModItems.ADAMANTIUM_HOE)
                .add(ModItems.TITANE_HOE)
                .add(ModItems.URU_HOE);

        getOrCreateTagBuilder(ItemTags.BOW_ENCHANTABLE).add(ModItems.HAWKEYE_BOW);
        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE).add(ModItems.HAWKEYE_BOW).add(ModItems.VIBRANIUM_SHIELD);
        getOrCreateTagBuilder(ItemTags.ARROWS).add(ModItems.EXPLOSIVE_ARROW);

        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR).add(ModItems.VIBRANIUM_HELMET).add(ModItems.ADAMANTIUM_HELMET).add(ModItems.TITANE_HELMET);
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR).add(ModItems.VIBRANIUM_CHESTPLATE).add(ModItems.ADAMANTIUM_CHESTPLATE).add(ModItems.TITANE_CHESTPLATE);
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR).add(ModItems.VIBRANIUM_LEGGINGS).add(ModItems.ADAMANTIUM_LEGGINGS).add(ModItems.TITANE_LEGGINGS);
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR).add(ModItems.VIBRANIUM_BOOTS).add(ModItems.ADAMANTIUM_BOOTS).add(ModItems.TITANE_BOOTS);

        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.VIBRANIUM_HELMET, ModItems.VIBRANIUM_CHESTPLATE, ModItems.VIBRANIUM_LEGGINGS, ModItems.VIBRANIUM_BOOTS)
                .add(ModItems.ADAMANTIUM_HELMET, ModItems.ADAMANTIUM_CHESTPLATE, ModItems.ADAMANTIUM_LEGGINGS, ModItems.ADAMANTIUM_BOOTS)
                .add(ModItems.TITANE_HELMET, ModItems.TITANE_CHESTPLATE, ModItems.TITANE_LEGGINGS, ModItems.TITANE_BOOTS);

        getOrCreateTagBuilder(ModTags.Items.VIBRANIUM_REPAIR).add(ModItems.VIBRANIUM);
        getOrCreateTagBuilder(ModTags.Items.ADAMANTIUM_REPAIR).add(ModItems.ADAMANTIUM);
        getOrCreateTagBuilder(ModTags.Items.TITANE_REPAIR).add(ModItems.TITANE);
        getOrCreateTagBuilder(ModTags.Items.URU_REPAIR).add(ModItems.URU);

        getOrCreateTagBuilder(ItemTags.PLANKS).add(ModBlocks.MAPLE_PLANKS.asItem());
        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN).add(ModBlocks.MAPLE_LOG.asItem(), ModBlocks.MAPLE_WOOD.asItem());
        getOrCreateTagBuilder(ItemTags.LEAVES).add(ModBlocks.MAPLE_LEAVES.asItem());
        getOrCreateTagBuilder(ItemTags.SAPLINGS).add(ModBlocks.MAPLE_SAPLING.asItem());
    }
}
