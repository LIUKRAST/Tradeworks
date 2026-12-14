package net.liukrast.tradeworks.datagen.loot;

import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class TradeworksBlockLootSubProvider extends BlockLootSubProvider {
    public TradeworksBlockLootSubProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        TradeworksBlocks.all().map(RegistryObject::get).forEach(this::dropSelf);
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return TradeworksBlocks.all().<Block>map(RegistryObject::get).toList();
    }
}
