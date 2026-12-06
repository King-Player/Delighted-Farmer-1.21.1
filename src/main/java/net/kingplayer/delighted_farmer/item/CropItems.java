package net.kingplayer.delighted_farmer.item;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MilkBucketItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CropItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DelightedFarmer.MODID);

    public static final DeferredItem<Item> CHILIPEPPER = ITEMS.register("chili_pepper",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).build())));

    public static final DeferredItem<Item> PEANUT = ITEMS.register("peanut",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(1F).build())));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
