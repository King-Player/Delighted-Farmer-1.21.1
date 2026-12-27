package net.kingplayer.delighted_farmer.block;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.block.custom.Bushs;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BushBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(DelightedFarmer.MODID);

    public static final DeferredBlock<Block> COFFEE_CHERRY_CRATE = registerBlock("coffee_cherry_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.75f).sound(SoundType.WOOD).mapColor(MapColor.COLOR_RED)));

    public static final DeferredBlock<Block> COFFEE_BUSH = BLOCKS.register("coffee_bush",
            () -> new Bushs.CoffeeBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CropItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
