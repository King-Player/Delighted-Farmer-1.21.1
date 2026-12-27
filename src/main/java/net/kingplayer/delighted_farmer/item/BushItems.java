package net.kingplayer.delighted_farmer.item;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BushItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DelightedFarmer.MODID);

    public static final DeferredItem<Item> COFFEE_CHERRY = ITEMS.register("coffee_cherry",
            () -> new ItemNameBlockItem(BushBlocks.COFFEE_BUSH.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(1F).fast().build())));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
