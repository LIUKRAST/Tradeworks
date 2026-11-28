package net.liukrast.tradeworks;

import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.liukrast.constants.Constants;
import net.liukrast.tradeworks.datagen.TradeworksDatagen;
import net.liukrast.tradeworks.registry.TradeworksBlockEntityTypes;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.liukrast.tradeworks.registry.TradeworksCreativeModeTabs;
import net.liukrast.tradeworks.registry.TradeworksItems;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredItem;

@Mod(Tradeworks.MOD_ID)
public class Tradeworks {
    public static final String MOD_ID = "tradeworks";
    public static final Constants CONSTANTS = Constants.of(MOD_ID);

    public Tradeworks(IEventBus eventBus, ModContainer modContainer) {
        TradeworksBlocks.register(eventBus);
        TradeworksItems.register(eventBus);
        TradeworksBlockEntityTypes.register(eventBus);
        TradeworksCreativeModeTabs.register(eventBus);
        eventBus.addListener(this::commonSetup);
        eventBus.addListener(TradeworksDatagen::gatherData);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        for (DeferredItem<?> entry : TradeworksItems.BLOCK_ITEMS) {
            Item item = entry.get();
            // Create's tooltips: the item description and kinetic stats, like Create's own blocks
            TooltipModifier.REGISTRY.register(item, new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                    .andThen(TooltipModifier.mapNull(KineticStats.create(item))));
            // Every block is a table cloth: they all share its description
            ItemDescription.useKey(item, "block.create.table_cloth");
        }
    }
}
