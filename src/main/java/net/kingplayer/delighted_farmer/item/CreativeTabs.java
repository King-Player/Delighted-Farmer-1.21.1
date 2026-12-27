package net.kingplayer.delighted_farmer.item;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DelightedFarmer.MODID);

    public static final Supplier<CreativeModeTab> MILK_ITEMS_TAB = CREATIVE_MODE_TAB.register("milk_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(MilkItems.GOATMILK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, "crop_items_tab"))
                    .title(Component.translatable("creativetab.delighted_farmer.milk_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(MilkItems.GOATMILK);
                        output.accept(MilkItems.SNIFFERMILK);
                    }).build());

    public static final Supplier<CreativeModeTab> CROP_ITEMS_TAB = CREATIVE_MODE_TAB.register("crop_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(CropItems.CHILI_PEPPER.get()))
                    .title(Component.translatable("creativetab.delighted_farmer.crop_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(CropItems.CHILI_PEPPER);
                        output.accept(CropItems.CHILI_PEPPER_SEEDS);
                        output.accept(CropBlocks.CHILI_PEPPER_CRATE);
                        output.accept(CropItems.PEANUT);
                        output.accept(CropBlocks.PEANUT_CRATE);
                        output.accept(CropItems.ASPARAGUS);
                        output.accept(CropItems.ASPARAGUS_SEEDS);
                        output.accept(CropBlocks.ASPARAGUS_CRATE);
                        output.accept(BushItems.COFFEE_CHERRY);
                        output.accept(BushBlocks.COFFEE_CHERRY_CRATE);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
