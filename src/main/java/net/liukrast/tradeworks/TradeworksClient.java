package net.liukrast.tradeworks;

import com.simibubi.create.CreateClient;
import com.simibubi.create.content.logistics.tableCloth.TableClothModel;
import net.liukrast.tradeworks.registry.TradeworksBlockEntityTypes;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.liukrast.tradeworks.registry.TradeworksPartialModels;
import net.minecraftforge.eventbus.api.IEventBus;

public class TradeworksClient {
    private TradeworksClient() {}

    static void init(IEventBus eventBus) {
        TradeworksPartialModels.init();
        eventBus.addListener(TradeworksBlockEntityTypes::registerRenderers);
        // Inverted table cloths use Create's table cloth model, which hides the cloth under items placed on it
        TradeworksBlocks.INVERTED_TABLE_CLOTHS.forEach(block ->
                CreateClient.MODEL_SWAPPER.getCustomBlockModels().register(block.getId(), TableClothModel::new));
    }
}
