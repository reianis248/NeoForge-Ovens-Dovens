package net.boundeddev.ovens_dovens.common.block.registries;

import net.boundeddev.ovens_dovens.OvensDovens;
import net.boundeddev.ovens_dovens.common.block.OvenBlock;
import net.boundeddev.ovens_dovens.common.item.registries.MiscItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CookingBlocks {
    public static final DeferredRegister.Blocks COOKINGBLOCK = DeferredRegister.createBlocks(OvensDovens.MOD_ID);

    public static final DeferredBlock<OvenBlock> OVEN = registerOvenBlock(
            "oven",
            () -> new OvenBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));


    private static <T extends Block> DeferredBlock<T> registerOvenBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = COOKINGBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        MiscItems.MISCITEM.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        COOKINGBLOCK.register(eventBus);
    }
}
