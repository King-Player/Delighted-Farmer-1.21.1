package net.kingplayer.delighted_farmer.item;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.fluid.MilkFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MilkBucketItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MilkItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DelightedFarmer.MODID);

    public static final DeferredItem<Item> SNIFFERMILK = ITEMS.register("sniffer_milk_bucket",
            () -> new BucketItem(MilkFluids.SNIFFER_MILK.get(), new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> GOATMILK = ITEMS.register("goat_milk_bucket",
            () -> new MilkBucketItem(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}


