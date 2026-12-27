package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.block.custom.Bushs;
import net.kingplayer.delighted_farmer.block.custom.Crops;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {


    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, DelightedFarmer.MODID, exFileHelper);
    }
    private String blockName(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    private ResourceLocation resourceBlock(String path) {
        return ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, ModelProvider.BLOCK_FOLDER + "/" + path);
    }

    @Override
    protected void registerStatesAndModels() {
        crateBlock(CropBlocks.CHILI_PEPPER_CRATE.get(), "chili_pepper");
        crateBlock(CropBlocks.PEANUT_CRATE.get(), "peanut");
        crateBlock(CropBlocks.ASPARAGUS_CRATE.get(), "asparagus");
        crateBlock(BushBlocks.COFFEE_CHERRY_CRATE.get(), "coffee_cherry");

        makeCrop((CropBlock) CropBlocks.CHILI_PEPPER_CROP.get(), "chili_pepper_stage", "chili_pepper_stage");
        makeCrop((CropBlock) CropBlocks.PEANUT_CROP.get(), "peanut_stage", "peanut_stage");
        makeCrop((CropBlock) CropBlocks.ASPARAGUS_CROP.get(), "asparagus_stage", "asparagus_stage");
        makeBush((SweetBerryBushBlock) BushBlocks.COFFEE_BUSH.get(),"coffee_cherry_stage","coffee_cherry_stage");
    }

    public void makeCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, block, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(((Crops.DelightedCropBlock) block).getAgeProperty()),
                ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, "block/" + textureName + state.getValue(((Crops.DelightedCropBlock) block).getAgeProperty()))).renderType("cutout"));

        return models;
    }

    public void makeBush(SweetBerryBushBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().cross(modelName + state.getValue(Bushs.DelightedBushBlock.AGE),
                ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, "block/" + textureName + state.getValue(Bushs.DelightedBushBlock.AGE))).renderType("cutout"));

        return models;
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void crateBlock (Block block, String cropName) {
        simpleBlockWithItem(block, models().cubeBottomTop(
                blockName(block),
                resourceBlock(cropName + "_crate_side"),
                resourceBlock("crate_bottom"),
                resourceBlock(cropName + "_crate_top")));
    }
}
