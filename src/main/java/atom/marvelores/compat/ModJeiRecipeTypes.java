package atom.marvelores.compat;

import atom.marvelores.MarvelOres;
import atom.marvelores.recipe.custom.CrusherRecipe;
import mezz.jei.api.recipe.RecipeType;

public class ModJeiRecipeTypes {
    public static final RecipeType<CrusherRecipe> CRUSHER =
            RecipeType.create(MarvelOres.MOD_ID, "crushing", CrusherRecipe.class);
}
