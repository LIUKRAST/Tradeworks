package net.liukrast.tradeworks;

import com.simibubi.create.CreateClient;
import com.simibubi.create.content.logistics.tableCloth.TableClothModel;
import net.liukrast.tradeworks.registry.TradeworksBlockEntityTypes;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.liukrast.tradeworks.registry.TradeworksPartialModels;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = Tradeworks.MOD_ID, dist = Dist.CLIENT)
public class TradeworksClient {
    public TradeworksClient(IEventBus eventBus, ModContainer ignored) {
        TradeworksPartialModels.init();
        eventBus.addListener(TradeworksBlockEntityTypes::registerRenderers);
        // Inverted table cloths use Create's table cloth model, which hides the cloth under items placed on it
        TradeworksBlocks.INVERTED_TABLE_CLOTHS.forEach(block ->
                CreateClient.MODEL_SWAPPER.getCustomBlockModels().register(block.getId(), TableClothModel::new));
    }
}
