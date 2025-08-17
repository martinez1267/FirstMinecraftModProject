

package com.mainModFolder.item;

import com.mainModFolder.tutorialmod;                 // your main class (if it's really lowercase)
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;            // <-- missing import
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, tutorialmod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB =
            CREATIVE_MODE_TABS.register("tutorial_tab", () ->
                    CreativeModeTab.builder()
                            .title(Component.translatable("creativetab.tutorial_tab"))
                            // If your item is named RAW_TUTORIAL, use that:
                            .icon(() -> new ItemStack(ModItems.RAW_TUTORIAL.get()))
                            .displayItems((params, out) -> {
                                out.accept(ModItems.RAW_TUTORIAL.get());
                                // add more items here as you create them
                                // out.accept(ModItems.TUTORIAL.get()); // only if it exists
                            })
                            .build()
            );

    private ModCreativeModeTabs() {}

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}





// package com.mainModFolder.item;

// import com.mainModFolder.tutorialmod;
// import com.mainModFolder.item.ModItems;

// import net.minecraft.core.registries.Registries;
// import net.minecraft.network.chat.Component;
// import net.minecraftforge.registries.DeferredRegister;
// import net.minecraft.world.item.CreativeModeTab;
// import net.minecraftforge.eventbus.api.IEventBus;

// import net.minecraftforge.registries.ForgeRegistries;
// import net.minecraftforge.registries.RegistryObject;






// public class ModCreativeModeTabs {
//     public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
//     DeferredRegister.create(Registries.CREATIVE_MODE_TAB, tutorialmod.MOD_ID);
    


// public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("tutorial_tab", () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TUTORIAL.get()))
// .title(Component.translatable("creativetab.tutorial_tab"))
// .displayItems((pParameters, pOutput) -> {
//     pOutput.accept(ModItems.TUTORIAL.get());
//     pOutput.accept(ModItems.RAW_TUTORIAL.get());
// })
// .build());



//     public static void register(IEventBus eventBus){
//         CREATIVE_MODE_TABS.register(eventBus);
//     }

// }
