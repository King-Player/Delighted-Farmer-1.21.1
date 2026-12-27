package net.kingplayer.delighted_farmer.datagen;

import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(CropItems.CHILI_PEPPER.getId(), new Compostable(0.35f, true),false)
                .add(CropItems.CHILI_PEPPER_SEEDS.getId(), new Compostable(0.25f, true),false)
                .add(CropItems.PEANUT.getId(), new Compostable(0.35f, true),false)
                .add(CropItems.ASPARAGUS.getId(), new Compostable(0.35f, true),false)
                .add(CropItems.ASPARAGUS_SEEDS.getId(), new Compostable(0.25f, true),false)
        ;
    }
}
