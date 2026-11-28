package net.liukrast.tradeworks.datagen.loot;

import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class TradeworksBlockLootSubProvider extends BlockLootSubProvider {
    public TradeworksBlockLootSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        TradeworksBlocks.all().map(DeferredBlock::get).forEach(this::dropSelf);
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return TradeworksBlocks.all().<Block>map(DeferredBlock::get).toList();
    }
}
