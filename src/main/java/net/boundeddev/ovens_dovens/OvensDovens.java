package net.boundeddev.ovens_dovens;

import net.boundeddev.ovens_dovens.common.block.blockentity.DovensBlockEntities;
import net.boundeddev.ovens_dovens.common.block.blockentity.OvenBlockEntity;
import net.boundeddev.ovens_dovens.common.block.registries.CookingBlocks;
import net.boundeddev.ovens_dovens.common.block.registries.FoodBlocks;
import net.boundeddev.ovens_dovens.common.item.registries.CutFruits;
import net.boundeddev.ovens_dovens.common.item.registries.DovenDishes;
import net.boundeddev.ovens_dovens.common.item.registries.DovenCookingTools;
import net.boundeddev.ovens_dovens.common.item.registries.MiscItems;
import net.boundeddev.ovens_dovens.common.screen.DovensMenuTypes;
import net.boundeddev.ovens_dovens.common.screen.OvenMenu;
import net.boundeddev.ovens_dovens.common.screen.OvenScreen;
import net.boundeddev.ovens_dovens.config.Config;
import net.boundeddev.ovens_dovens.core.OvensDovensCreativeTabs;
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
@Mod(OvensDovens.MOD_ID)
public class OvensDovens {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "ovens_dovens";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public OvensDovens(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        /**
        modEventBus.addListener(this::addCreative);
        **/
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);


        OvensDovensCreativeTabs.register(modEventBus);
        DovensMenuTypes.register(modEventBus);
        DovensBlockEntities.register(modEventBus);

        CutFruits.register(modEventBus);
        DovenDishes.register(modEventBus);
        DovenCookingTools.register(modEventBus);
        MiscItems.register(modEventBus);

        FoodBlocks.register(modEventBus);
        CookingBlocks.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
/**
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(CutFruits.EXAMPLE_ITEM);
            event.accept(ExampleBlocks.EXAMPLE_BLOCK);
        }
    }
**/

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
