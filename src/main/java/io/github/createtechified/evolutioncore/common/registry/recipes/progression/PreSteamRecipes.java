package io.github.createtechified.evolutioncore.common.registry.recipes.progression;

import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
import io.github.createtechified.evolutioncore.EvolutionCoreMod;
import io.github.createtechified.evolutioncore.common.registry.EvoItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;

public class PreSteamRecipes {
    public static void init(RecipeOutput c) {
        VanillaRecipeHelper.addShapedRecipe(c, EvolutionCoreMod.id("compressed_clay"),
                GTItems.COMPRESSED_CLAY.asStack(4),
                "BBB", "BFB", "BBB",
                'B', Items.CLAY_BALL,
                'F', GTItems.WOODEN_FORM_BRICK);
        VanillaRecipeHelper.addShapedRecipe(c, EvolutionCoreMod.id("fireclay_ball"),
                EvoItems.FIRECLAY_BALL.asStack(2),
                "DDD", "DWD", "DDD",
                'D', new MaterialEntry(TagPrefix.dust, GTMaterials.Fireclay),
                'W', GTMaterials.Water.get().getBucket());
        VanillaRecipeHelper.addShapedRecipe(c, EvolutionCoreMod.id("compressed_fireclay"),
                GTItems.COMPRESSED_FIRECLAY.asStack(4),
                "BBB", "BFB", "BBB",
                'B', EvoItems.FIRECLAY_BALL,
                'F', GTItems.WOODEN_FORM_BRICK);
    }
}
