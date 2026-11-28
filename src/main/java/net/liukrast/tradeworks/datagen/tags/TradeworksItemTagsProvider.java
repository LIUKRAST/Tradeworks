package net.liukrast.tradeworks.datagen.tags;

import com.simibubi.create.AllTags;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class TradeworksItemTagsProvider extends ItemTagsProvider {
    public TradeworksItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Tradeworks.CONSTANTS.getModId(), existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var tableCloths = tag(AllTags.AllItemTags.TABLE_CLOTHS.tag);
        TradeworksBlocks.all().forEach(block -> tableCloths.add(block.get().asItem()));
        var dyed = tag(AllTags.AllItemTags.DYED_TABLE_CLOTHS.tag);
        for (DeferredBlock<? extends Block> cloth : TradeworksBlocks.INVERTED_TABLE_CLOTHS)
            dyed.add(cloth.get().asItem());
    }
}
