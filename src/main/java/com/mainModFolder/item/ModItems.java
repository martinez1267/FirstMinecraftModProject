

package com.mainModFolder.item;
import com.mainModFolder.item.ModItems;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    // Use your mod id constant from TutorialMod



    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "tutorialmod");




    // Example item so you can see it compile & show up
    public static final RegistryObject<Item> RAW_TUTORIAL =
            ITEMS.register("raw_tutorial", () -> new Item(new Item.Properties()));

    private ModItems() {}


    public static final RegistryObject<Item> TUTORIAL =
            ITEMS.register("tutorial", () -> new Item(new Item.Properties()));




//TAG_TO_MAIN_FILE
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }





    // Optional: helper to add items to a vanilla creative tab
    public static void addToCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(RAW_TUTORIAL.get()); // safe here
        }
    }
}





// package item;

// import net.minecraft.world.item.Item;
// import net.minecraftforge.registries.ForgeRegistries;
// import net.minecraftforge.registries.RegistryObject;
// import net.minecraftforge.eventbus.api.IEventBus;
// import net.minecraftforge.registries.DeferredRegister;

// public class modItems {
//     public static final DeferredRegister<Item> ITEMS =
//     DeferredRegister.create(ForgeRegistries.ITEMS, java.MOD_ID);

//     public static void register(IEventBus eventBus) {
//         ITEMS.register(eventBus);
//     }


// }

