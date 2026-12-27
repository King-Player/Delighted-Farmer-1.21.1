package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.block.custom.Crops;
import net.kingplayer.delighted_farmer.item.BushItems;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Set;
import java.util.stream.Stream;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(CropBlocks.CHILI_PEPPER_CRATE.get());
        dropSelf(CropBlocks.PEANUT_CRATE.get());
        dropSelf(CropBlocks.ASPARAGUS_CRATE.get());
        dropSelf(BushBlocks.COFFEE_CHERRY_CRATE.get());

        cropDrop(this, CropBlocks.CHILI_PEPPER_CROP, CropItems.CHILI_PEPPER, CropItems.CHILI_PEPPER_SEEDS);
        cropDrop(this, CropBlocks.PEANUT_CROP, CropItems.PEANUT, CropItems.PEANUT);
        cropDrop(this, CropBlocks.ASPARAGUS_CROP, CropItems.ASPARAGUS, CropItems.ASPARAGUS_SEEDS);

        bushDrop(this, BushBlocks.COFFEE_BUSH, BushItems.COFFEE_CHERRY);

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {

        return Stream.concat(
                CropBlocks.BLOCKS.getEntries().stream(),
                BushBlocks.BLOCKS.getEntries().stream()
        ).map(Holder::value)::iterator;
    }

    private void cropDrop(ModBlockLootTableProvider self, DeferredBlock<Block> block, DeferredItem<Item> crop, DeferredItem<Item> seed){
        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(Crops.DelightedCropBlock.AGE, 3));
        self.add(block.get(), self.createCropDrops(block.get(),
                crop.get(), seed.get(), lootItemConditionBuilder));
    }

    private void bushDrop(ModBlockLootTableProvider self, DeferredBlock<Block> bush, DeferredItem<Item> fruit){
        HolderLookup.RegistryLookup<Enchantment> registrylookup = self.registries.lookupOrThrow(Registries.ENCHANTMENT);

        self.add(bush.get(), block -> self.applyExplosionDecay(
                block, LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(bush.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(fruit.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(bush.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(fruit.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));
    }
}
