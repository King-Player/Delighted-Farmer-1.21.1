package net.kingplayer.delighted_farmer.fluid;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.item.MilkItems;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class MilkFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, DelightedFarmer.MODID);
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, DelightedFarmer.MODID);

    public static final DeferredHolder<FluidType, FluidType> SNIFFER_MILK_TYPE = FLUID_TYPES.register("sniffer_milk",
            id -> new FluidType(FluidType.Properties.create()
                    .descriptionId(Util.makeDescriptionId("fluid", id))
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
            ));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SNIFFER_MILK = FLUIDS.register("sniffer_milk",
            () -> new BaseFlowingFluid.Source(MilkFluids.SNIFFER_MILK_PROPERTIES));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_SNIFFER_MILK = FLUIDS.register("flowing_sniffer_milk",
            () -> new BaseFlowingFluid.Flowing(MilkFluids.SNIFFER_MILK_PROPERTIES));

    public static final BaseFlowingFluid.Properties SNIFFER_MILK_PROPERTIES = new BaseFlowingFluid.Properties(SNIFFER_MILK_TYPE, SNIFFER_MILK, FLOWING_SNIFFER_MILK)
            .bucket(MilkItems.SNIFFERMILK);


    //GOAT MILK FLUID IMPLEMENTATION

    public static final DeferredHolder<FluidType, FluidType> GOAT_MILK_TYPE = FLUID_TYPES.register("goat_milk",
            id -> new FluidType(FluidType.Properties.create()
                    .descriptionId(Util.makeDescriptionId("fluid", id))
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
            ));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> GOAT_MILK = FLUIDS.register("goat_milk",
            () -> new BaseFlowingFluid.Source(MilkFluids.GOAT_MILK_PROPERTIES));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_GOAT_MILK = FLUIDS.register("flowing_goat_milk",
            () -> new BaseFlowingFluid.Flowing(MilkFluids.GOAT_MILK_PROPERTIES));

    public static final BaseFlowingFluid.Properties GOAT_MILK_PROPERTIES = new BaseFlowingFluid.Properties(GOAT_MILK_TYPE, GOAT_MILK, FLOWING_GOAT_MILK)
            .bucket(MilkItems.GOATMILK);

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
        FLUID_TYPES.register(eventBus);
    }

}
