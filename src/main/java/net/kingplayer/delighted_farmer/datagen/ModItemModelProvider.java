package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.item.BushItems;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.kingplayer.delighted_farmer.item.MilkItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DelightedFarmer.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(MilkItems.GOATMILK.get());
        basicItem(MilkItems.SNIFFERMILK.get());

        basicItem(CropItems.CHILI_PEPPER.get());
        basicItem(CropItems.CHILI_PEPPER_SEEDS.get());
        basicItem(CropItems.PEANUT.get());
        basicItem(CropItems.ASPARAGUS.get());
        basicItem(CropItems.ASPARAGUS_SEEDS.get());

        basicItem(BushItems.COFFEE_CHERRY.get());
    }
}
