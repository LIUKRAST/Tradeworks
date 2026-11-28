package net.liukrast.tradeworks.datagen;

import net.liukrast.tradeworks.datagen.loot.TradeworksBlockLootSubProvider;
import net.liukrast.tradeworks.datagen.tags.TradeworksBlockTagsProvider;
import net.liukrast.tradeworks.datagen.tags.TradeworksItemTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class TradeworksDatagen {
    private TradeworksDatagen() {}

    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new TradeworksLanguageProvider(output));
        generator.addProvider(event.includeClient(), new TradeworksBlockStateProvider(output, helper));
        generator.addProvider(event.includeClient(), new TradeworksItemModelProvider(output, helper));

        var blockTags = new TradeworksBlockTagsProvider(output, lookup, helper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new TradeworksItemTagsProvider(output, lookup, blockTags.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new TradeworksRecipeProvider(output, lookup));
        generator.addProvider(event.includeServer(), new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(TradeworksBlockLootSubProvider::new, LootContextParamSets.BLOCK)), lookup));
    }
}
