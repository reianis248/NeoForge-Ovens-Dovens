package net.boundeddev.ovens_dovens.common.block.registries.cooking;

import net.boundeddev.ovens_dovens.OvensDovens;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CookingBlocks {
    public static final DeferredRegister.Blocks COOKINGBLOCK = DeferredRegister.createBlocks(OvensDovens.MOD_ID);

    public static final DeferredBlock<Block> OVEN = COOKINGBLOCK.register(
            "oven",
            () -> new OvenBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));


    public static void register(IEventBus eventBus) {
        COOKINGBLOCK.register(eventBus);
    }
}
