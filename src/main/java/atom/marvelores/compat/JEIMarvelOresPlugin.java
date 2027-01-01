package atom.marvelores.compat;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.recipe.ModRecipes;
import atom.marvelores.screen.custom.CrusherScreen;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.recipe.v1.sync.SynchronizedRecipes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.input.RecipeInput;
import net.minecraft.util.Identifier;

import java.util.List;

@JeiPlugin
public class JEIMarvelOresPlugin implements IModPlugin {
    public static SynchronizedRecipes recipeMap = null;

    public JEIMarvelOresPlugin() {
        ClientRecipeSynchronizedEvent.EVENT.register((client, recipes) -> recipeMap = recipes);
    }

    @Override
    public Identifier getPluginUid() {
        return Identifier.of(MarvelOres.MOD_ID, "jei_plugin");
    }

    private <I extends RecipeInput, T extends Recipe<I>> List<RecipeEntry<T>> getRecipes(SynchronizedRecipes map, RecipeType<T> type) {
        return map == null ? List.of() : List.copyOf(map.getAllOfType(type));
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new CrusherRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(ModJeiRecipeTypes.CRUSHER, this.getRecipes(recipeMap, ModRecipes.CRUSHER_TYPE));
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(CrusherScreen.class, 74, 30, 22, 20, ModJeiRecipeTypes.CRUSHER);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(ModJeiRecipeTypes.CRUSHER, new ItemStack(ModBlocks.CRUSHER.asItem()));
    }
}
