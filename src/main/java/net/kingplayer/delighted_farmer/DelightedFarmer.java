package net.kingplayer.delighted_farmer;

import net.kingplayer.delighted_farmer.block.BushBlocks;
import net.kingplayer.delighted_farmer.block.CropBlocks;
import net.kingplayer.delighted_farmer.fluid.MilkFluids;
import net.kingplayer.delighted_farmer.item.BushItems;
import net.kingplayer.delighted_farmer.item.CreativeTabs;
import net.kingplayer.delighted_farmer.item.CropItems;
import net.kingplayer.delighted_farmer.item.MilkItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(DelightedFarmer.MODID)
public class DelightedFarmer {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "delighted_farmer";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public DelightedFarmer(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        CreativeTabs.register(modEventBus);
        MilkItems.register(modEventBus);
        MilkFluids.register(modEventBus);
        CropBlocks.register(modEventBus);
        CropItems.register(modEventBus);
        BushBlocks.register(modEventBus);
        BushItems.register(modEventBus);


        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab


        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

}



/* TODO
CROPS:
Asparagus
Chili Pepper
Peanuts
Sweet Potato
Cinnamon
Corn

Fruits:
Peach
Plum
Coffee
Pineapple
Orange
Lemon
Nut/Nuts of some variety
Cranberries
Pomegranate
Lime
Lychee
Coconut


Other:
Squid Tentacles / calamari
Salt

Foods:
Jams
Juices - Juicer
Jellies
Pickles

Other:
Crushing recipe as manual create crusher:
sugar, blaze, flour, bone, cinnamon
Peanut Allergies for specific players
 */