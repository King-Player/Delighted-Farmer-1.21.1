package net.kingplayer.delighted_farmer.event;

import net.kingplayer.delighted_farmer.DelightedFarmer;
import net.kingplayer.delighted_farmer.fluid.MilkFluids;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = DelightedFarmer.MODID, value = Dist.CLIENT)
public class ModClientEvents {

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL =
                    ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, "block/sniffer_milk_still");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL;
            }
        }, MilkFluids.SNIFFER_MILK_TYPE.get());
        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL =
                    ResourceLocation.fromNamespaceAndPath(DelightedFarmer.MODID, "block/goat_milk_still");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL;
            }
        }, MilkFluids.GOAT_MILK_TYPE.get());
    }
}
