package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.item.BushItems;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        cropBlock(recipeOutput, CropItems.CHILI_PEPPER, CropBlocks.CHILI_PEPPER_CRATE, "chili_pepper");
        cropBlock(recipeOutput, CropItems.PEANUT, CropBlocks.PEANUT_CRATE, "peanut");
        cropBlock(recipeOutput, CropItems.ASPARAGUS, CropBlocks.ASPARAGUS_CRATE, "asparagus");
        cropBlock(recipeOutput, BushItems.COFFEE_CHERRY, BushBlocks.COFFEE_CHERRY_CRATE, "coffee_cherry");
    }

    private void cropBlock(RecipeOutput recipeOutput, DeferredItem<Item> item, DeferredBlock<Block> block, String name){
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, block.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', item.get())
                .unlockedBy("has_%s".formatted(name), has(item)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, item, 9)
                .requires(block)
                .unlockedBy("has_%s_crate".formatted(name), has(block)).save(recipeOutput);
    }

}
