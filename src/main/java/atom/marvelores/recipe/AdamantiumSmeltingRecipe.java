package atom.marvelores.recipe;

import atom.marvelores.block.ModBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class AdamantiumSmeltingRecipe extends AbstractCookingRecipe {
    public AdamantiumSmeltingRecipe(ResourceLocation id, String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) {
        super(ModRecipes.ADAMANTIUM_SMELTING_TYPE.get(), id, group, category, ingredient, result, experience, cookingTime);
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(ModBlocks.ADAMANTIUM_FURNACE.get());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.ADAMANTIUM_SMELTING_SERIALIZER.get();
    }
}
