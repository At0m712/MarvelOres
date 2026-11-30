package atom.marvelores.block.entity.custom;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.ModBlockEntities;
import atom.marvelores.item.ModItems;
import atom.marvelores.mixin.AbstractFurnaceBlockEntityAccessor;
import atom.marvelores.recipe.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public class AdamantiumFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    private static final Component CONTAINER_NAME = Component.translatable("container.marvelores.adamantium_furnace");

    @SuppressWarnings("unchecked")
    public AdamantiumFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ADAMANTIUM_FURNACE_BE.get(), pos, state, ModRecipes.ADAMANTIUM_SMELTING_TYPE.get());
        RecipeManager.CachedCheck<SingleRecipeInput, AbstractCookingRecipe> getter = (input, level) -> {
            Optional<? extends RecipeHolder<? extends AbstractCookingRecipe>> match =
                    level.getRecipeManager().getRecipeFor(ModRecipes.ADAMANTIUM_SMELTING_TYPE.get(), input, level);
            if (match.isPresent()) {
                return (Optional<RecipeHolder<AbstractCookingRecipe>>) (Optional<?>) match;
            }

            match = level.getRecipeManager().getRecipeFor(ModRecipes.VIBRANIUM_SMELTING_TYPE.get(), input, level);
            if (match.isPresent()) {
                return (Optional<RecipeHolder<AbstractCookingRecipe>>) (Optional<?>) match;
            }

            match = level.getRecipeManager().getRecipeFor(RecipeType.BLASTING, input, level);
            if (match.isPresent()) {
                return (Optional<RecipeHolder<AbstractCookingRecipe>>) (Optional<?>) match;
            }

            match = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, input, level);
            return (Optional<RecipeHolder<AbstractCookingRecipe>>) (Optional<?>) match;
        };
        ((AbstractFurnaceBlockEntityAccessor) this).marvelores$setQuickCheck(getter);
    }

    @Override
    protected Component getDefaultName() {
        return CONTAINER_NAME;
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory playerInventory) {
        return new FurnaceMenu(containerId, playerInventory, this, this.dataAccess) {
            @Override
            protected boolean canSmelt(ItemStack stack) {
                return super.canSmelt(stack)
                        || stack.is(ModItems.RAW_ADAMANTIUM)
                        || stack.is(ModBlocks.ADAMANTIUM_ORE.asItem())
                        || stack.is(ModBlocks.ADAMANTIUM_DEEPSLATE_ORE.asItem())
                        || stack.is(ModItems.RAW_URU)
                        || stack.is(ModBlocks.URU_ORE.asItem());
            }
        };
    }
}
