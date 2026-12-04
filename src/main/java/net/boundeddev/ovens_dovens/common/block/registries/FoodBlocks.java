package net.boundeddev.ovens_dovens.common.block.registries;

import net.boundeddev.ovens_dovens.OvensDovens;
import net.boundeddev.ovens_dovens.common.item.registries.CutFruits;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class FoodBlocks {
    public static final DeferredRegister.Blocks FOODBLOCK = DeferredRegister.createBlocks(OvensDovens.MOD_ID);

    public static final DeferredBlock<Block> APPLE_BLOCK = registerFoodBlock(
            "apple_block",
            () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ORANGE_BLOCK = registerFoodBlock(
            "orange_block",
            () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> TOMATO_BLOCK = registerFoodBlock(
            "tomato_block",
            () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> PLUM_BLOCK = registerFoodBlock(
            "plum_block",
            () -> new Block(BlockBehaviour.Properties.of()));


    private static <T extends Block> DeferredBlock<T> registerFoodBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = FOODBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CutFruits.CUTFRUIT.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        FOODBLOCK.register(eventBus);
    }
}
