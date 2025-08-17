package com.mainModFolder.block;


// import com.mainModFolder.tutorialmod;
// import com.mainModFolder.item.ModItems;
// import com.mainModFolder.block.ModBlocks;
// import net.minecraft.world.level.block.Block;

// import net.minecraftforge.eventbus.api.IEventBus;
// import net.minecraftforge.registries.DeferredRegister;
// import net.minecraftforge.registries.ForgeRegistries;
// import net.minecraftforge.registries.RegistryObject;
// import net.minecraft.world.item.Item;


import com.mainModFolder.tutorialmod;
import com.mainModFolder.item.ModItems;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;



import com.mainModFolder.tutorialmod;
import com.mainModFolder.item.ModItems;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, tutorialmod.MOD_ID);

    // Example block
    public static final RegistryObject<Block> TUTORIAL_BLOCK =
            registerBlock("tutorial_block",
                    () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));

    private ModBlocks() {}

    /** Registers the block and its item form */
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> reg = BLOCKS.register(name, block);
        registerBlockItem(name, reg);
        return reg;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}



// public class ModBlocks {
//     public static final DeferredRegister<Block> BLOCKS =
//     DeferredRegister.create(ForgeRegistries.BLOCKS, tutorialmod.MOD_ID);


//     public static final RegistryObject<T> registerBlock("tutorial_block",
//      () -> new Block(BlockBehavior.Properties.copy(Blocks.IRON_BLOCK)));




//     private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
//     RegistryObject<T> toReturn = BLOCKS.register(name, block);
//     registerBlockItem(name, toReturn);
//     return toReturn;
// }

//     private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {

//         return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
//     }

//     public static void register(IEventBus eventBus) {
//         BLOCKS.register(eventBus);
//     }


// }
