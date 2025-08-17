

package com.mainModFolder;

import com.mainModFolder.item.ModCreativeModeTabs;
import com.mainModFolder.item.ModItems;
import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(tutorialmod.MOD_ID) // must match mods.toml
public class tutorialmod {
    public static final String MOD_ID = "tutorialmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public tutorialmod() {
        // This is the MOD event bus (lifecycle events)
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register lifecycle listeners on the MOD bus
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);

        // Register ourselves on the Forge (gameplay) bus
        MinecraftForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);
    }








    // Runs during mod-common setup (network registrations, capabilities, etc.)
    private void commonSetup(final FMLCommonSetupEvent event) {
        // enqueueWork(...) if you need to touch registries after they are ready
        // event.enqueueWork(() -> { ... });
    }

    // Add your items/blocks to creative tabs here
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        // Example:
        // if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
        //     event.accept(MyRegistry.MY_ITEM.get());
        // }

        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS){
            event.accept(ModItems.RAW_TUTORIAL);
            event.accept(ModItems.TUTORIAL);
        }
    }

    // Forge (gameplay) events go here
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Server starting with {}", MOD_ID);
    }

    // Client-only lifecycle events
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // client init (render layers, keybinds, screens, etc.)
        }
    }

}















// package com.mainModFolder;

// import com.mojang.logging.LogUtils;
// import net.minecraftforge.api.distmarker.Dist;
// import net.minecraftforge.common.MinecraftForge;
// import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
// import net.minecraftforge.event.server.ServerStartingEvent;
// import  net.minecraftforge.eventbus.api.IEventBus;
// import net.minecraftforge.eventbus.api.SubscribeEvent;
// import net.minecraftforge.fml.common.Mod;
// import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
// import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
// import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
// import org.slf4j.Logger;

// // The value here should match an entry in the META-INF/mods.toml file

// @Mod(TutorialMod.MOD_ID)
// public class TutorialMod {
//     public static final String MOD_ID = "tutorialmod";
//     public static final Logger LOGGER = LogUtils.getLogger();

//     public TutorialMod() {
//         IEventBus modeventBus = FMLJavaModLoadingContext.get().getModEventBus();

//         ModEventBus.addListener(this::commonSetup);

//         MinecraftForge.EVENT_BUS.register(this);
//         ModEventBus.addListener(this::addCreative);
//     }
// private void commonSetup(final FMLCommonSetupEvent event){

// }

// private void addCreative(BuildCreativeModeTabContentsEvent event){

// }

// @SubscribeEvent
// public void onServerStarting(ServerStartingEvent event){

// }

// @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
// public static class ClientModEvents{
//     @SubscribeEvent
//     public static void onClientSetup(FMLClientSetupEvent event){

//     }
// }


// }


// package com.bridge;



// // import net.minecraftforge.event.TickEvent.PlayerTickEvent;
// // import net.minecraftforge.eventbus.api.SubscribeEvent;
// // import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

// import net.minecraftforge.fml.common.Mod;


// @Mod("epicstats_ars_bridge")
// public class EpicStatsArsBridge{

//     public EpicStatsArsBridge(){

//         System.out.println("EpicStatsArsBridge loaded");
//     }
// }




// @EventBusSubscriber
// class PlayerTickHandler{

//     @SubscribeEvent
//     public static void onPlayerTick(PlayerTickEvent event) {
//         if (event.player.level().isClientSide) return;
//     System.out.println("Player Ticked: " + event.player.getName().getString());    
//     }
// }

 

















// // /*package com.bridge;

// // import com.hollingsworth.arsnouveau.api.ArsNouveauAPI;
// // import net.minecraft.world.entity.player.Player;
// // import net.minecraftforge.eventbus.api.SubscribeEvent;
// // import net.minecraftforge.fml.common.Mod;

// // //  <-- import the actual Epic‑Stats event once you decompile the mod.
// // import net.felinamods.epicstatsmodremastered.events.PlayerStatLevelUpEvent;
// // import com.hollingsworth.arsnouveau.api.event.MaxManaCalcEvent;







// // @Mod.EventBusSubscriber(modid = "epicstats_ars_bridge", bus = Mod.EventBusSubscriber.Bus.FORGE)
// // public final class EpicStatsArsBridge {

// //     private static final int BASE_XP   = 25;  // flat Ars XP
// //     private static final int PER_LEVEL = 5;   // extra per stat level
// //     private static final int MANA_BONUS = 10; // mana per Intelligence level





    
// //     /** 1) Give Ars experience whenever a stat levels. */
// //     @SubscribeEvent
// //     public static void onStatLevel(PlayerStatLevelUpEvent e) {
// //         Player player = e.getEntity();
// //         int level     = e.getNewLevel();                   // 1,2,3…

// //         int xp = BASE_XP + PER_LEVEL * level;
// //         ArsNouveauAPI.addPlayerExperience(player, xp);
// //     }







// //     /** 2) Increase max mana based on the Intelligence stat. */
// //     @SubscribeEvent
// //     public static void onMaxMana(MaxManaCalcEvent e) {
// //         Player player = e.getPlayer();
// //         player.getCapability(
// //                 net.felinamods.epicstatsmodremastered.network
// //                      .EpicStatsModRemasteredModVariables.PlayerVariablesProvider.PLAYER_VARIABLES_CAPABILITY
// //         ).ifPresent(vars -> {
// //             int intLevel = vars.intelligenceLevel;         // field name may differ
// //             e.setMaxMana(e.getMaxMana() + intLevel * MANA_BONUS);
// //         });
// //     }
// // }
// // */*/ */

// import net.minecraftforge.fml.common.Mod;
