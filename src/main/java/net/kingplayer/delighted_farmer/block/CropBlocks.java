package net.kingplayer.delighted_farmer.block;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.block.custom.Crops;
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

public class CropBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(DelightedFarmer.MODID);

    public static final DeferredBlock<Block> CHILI_PEPPER_CRATE = registerBlock("chili_pepper_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.75f).sound(SoundType.WOOD).mapColor(MapColor.COLOR_RED)));

    public static final DeferredBlock<Block> PEANUT_CRATE = registerBlock("peanut_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.75f).sound(SoundType.WOOD).mapColor(MapColor.COLOR_BROWN)));

    public static final DeferredBlock<Block> ASPARAGUS_CRATE = registerBlock("asparagus_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.75f).sound(SoundType.WOOD).mapColor(MapColor.COLOR_GREEN)));


    public static final DeferredBlock<Block> CHILI_PEPPER_CROP = BLOCKS.register("chili_pepper_crop",
            () -> new Crops.ChilliPepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS)));

    public static final DeferredBlock<Block> PEANUT_CROP = BLOCKS.register("peanut_crop",
            () -> new Crops.PeanutCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POTATOES)));

    public static final DeferredBlock<Block> ASPARAGUS_CROP = BLOCKS.register("asparagus_crop",
            () -> new Crops.AsparagusCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS)));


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
