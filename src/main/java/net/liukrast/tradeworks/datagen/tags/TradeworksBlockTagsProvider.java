package net.liukrast.tradeworks.datagen.tags;

import com.simibubi.create.AllTags;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class TradeworksBlockTagsProvider extends BlockTagsProvider {
    public TradeworksBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Tradeworks.CONSTANTS.getModId(), existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var tableCloths = tag(AllTags.AllBlockTags.TABLE_CLOTHS.tag);
        var insideStep = tag(BlockTags.INSIDE_STEP_SOUND_BLOCKS);
        var axe = tag(BlockTags.MINEABLE_WITH_AXE);
        var pickaxe = tag(BlockTags.MINEABLE_WITH_PICKAXE);
        for (var shelf : TradeworksBlocks.allShelves().toList()) {
            Block block = shelf.get();
            tableCloths.add(block);
            insideStep.add(block);
        }
        TradeworksBlocks.allShelves().forEach(shelf -> {
            boolean casing = TradeworksBlocks.CASINGS.stream().anyMatch(c -> shelf.getId().getPath().startsWith(c.name() + "_"));
            (casing ? pickaxe : axe).add(shelf.get());
        });
        var combinationStep = tag(BlockTags.COMBINATION_STEP_SOUND_BLOCKS);
        for (DeferredBlock<? extends Block> cloth : TradeworksBlocks.INVERTED_TABLE_CLOTHS) {
            tableCloths.add(cloth.get());
            combinationStep.add(cloth.get());
            axe.add(cloth.get());
        }
    }
}
