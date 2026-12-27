package net.kingplayer.delighted_farmer.block.custom;

import net.kingplayer.delighted_farmer.item.CropItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Crops {

    public static class DelightedCropBlock extends CropBlock {
        public static final int MAX_AGE = 3;
        public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 3);
        private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
                Block.box(0,0,0,16,2,16),
                Block.box(0,0,0,16,4,16),
                Block.box(0,0,0,16,6,16),
                Block.box(0,0,0,16,8,16)};

        public DelightedCropBlock(Properties properties) {
            super(properties);
        }

        @Override
        protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return SHAPE_BY_AGE[state.getValue(AGE)];
        }

        @Override
        public IntegerProperty getAgeProperty() {
            return AGE;
        }

        @Override
        public int getMaxAge() {
            return MAX_AGE;
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(AGE);
        }
    }
    public static class ChilliPepperCropBlock extends DelightedCropBlock{
        public ChilliPepperCropBlock(Properties properties) {
            super(properties);
        }
        @Override
        protected ItemLike getBaseSeedId() {
            return CropItems.CHILI_PEPPER_SEEDS;
        }
    }

    public static class PeanutCropBlock extends DelightedCropBlock{
        public PeanutCropBlock(Properties properties) {
            super(properties);
        }
        @Override
        protected ItemLike getBaseSeedId() {
            return CropItems.PEANUT;
        }
    }

    public static class AsparagusCropBlock extends DelightedCropBlock{
        public AsparagusCropBlock(Properties properties) {
            super(properties);
        }
        @Override
        protected ItemLike getBaseSeedId() {
            return CropItems.ASPARAGUS_SEEDS;
        }
    }
}
