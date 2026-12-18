package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.block.custom.Crops;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(CropBlocks.CHILI_PEPPER_CRATE.get());
        dropSelf(CropBlocks.PEANUT_CRATE.get());

        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(CropBlocks.CHILI_PEPPER_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(Crops.ChilliPepperCropBlock.AGE, 3));
        this.add(CropBlocks.CHILI_PEPPER_CROP.get(), this.createCropDrops(CropBlocks.CHILI_PEPPER_CROP.get(),
                CropItems.CHILI_PEPPER.get(), CropItems.CHILI_PEPPER_SEEDS.get(), lootItemConditionBuilder));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return CropBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
