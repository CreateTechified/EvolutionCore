package io.github.createtechified.evolutioncore.common.registry.recipes.progression;

import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
import io.github.createtechified.evolutioncore.EvolutionCoreMod;
import io.github.createtechified.evolutioncore.common.registry.EvoBlocks;
import net.minecraft.data.recipes.RecipeOutput;

public class SteamULVRecipes {
    public static void init(RecipeOutput c) {
        lp(c);
        hp(c);
        ulv(c);
    }
    private static void lp(RecipeOutput c) {
        VanillaRecipeHelper.addShapedRecipe(c, EvolutionCoreMod.id("lp_steam_machine_hull"),
                EvoBlocks.LP_STEAM_MACHINE_HULL.asStack(),
                "PPP", "CWC", "FBF",
                'P', new MaterialEntry(TagPrefix.plateDouble, GTMaterials.Bronze),
                'C', GTBlocks.CASING_BRONZE_BRICKS,
                'F', GTBlocks.CASING_PRIMITIVE_BRICKS,
                'B', GTBlocks.BRONZE_BRICKS_HULL,
                'W', CustomTags.CRAFTING_WRENCHES);
    }
    private static void hp(RecipeOutput c) {
        VanillaRecipeHelper.addShapedRecipe(c, EvolutionCoreMod.id("hp_steam_machine_hull"),
                EvoBlocks.HP_STEAM_MACHINE_HULL.asStack(),
                "PPP", "CWC", "FBF",
                'P', new MaterialEntry(TagPrefix.plateDouble, GTMaterials.Steel),
                'C', EvoBlocks.HP_STEAM_MACHINE_CASING,
                'F', GTBlocks.CASING_PRIMITIVE_BRICKS,
                'B', GTBlocks.STEEL_BRICKS_HULL,
                'W', CustomTags.CRAFTING_WRENCHES);
    }
    private static void ulv(RecipeOutput c) {

    }
}
