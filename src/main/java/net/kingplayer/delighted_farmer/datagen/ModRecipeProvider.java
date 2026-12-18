package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CropBlocks.CHILI_PEPPER_CRATE.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', CropItems.CHILI_PEPPER.get())
                .unlockedBy("has_chili_pepper", has(CropItems.CHILI_PEPPER)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CropBlocks.PEANUT_CRATE.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', CropItems.PEANUT.get())
                .unlockedBy("has_peanut", has(CropItems.PEANUT)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CropItems.CHILI_PEPPER, 9)
                .requires(CropBlocks.CHILI_PEPPER_CRATE)
                .unlockedBy("has_chili_pepper_crate", has(CropBlocks.CHILI_PEPPER_CRATE)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CropItems.PEANUT, 9)
                .requires(CropBlocks.PEANUT_CRATE)
                .unlockedBy("has_peanut_crate", has(CropBlocks.PEANUT_CRATE)).save(recipeOutput);
    }
}
