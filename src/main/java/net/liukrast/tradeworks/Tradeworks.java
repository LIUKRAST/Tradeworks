package net.liukrast.tradeworks;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockItem;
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
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;

@Mod(Tradeworks.MOD_ID)
public class Tradeworks {
    public static final String MOD_ID = "tradeworks";
    public static final Constants CONSTANTS = Constants.of(MOD_ID);

    public Tradeworks() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        TradeworksBlocks.register(eventBus);
        TradeworksItems.register(eventBus);
        TradeworksBlockEntityTypes.register(eventBus);
        TradeworksCreativeModeTabs.register(eventBus);
        eventBus.addListener(this::commonSetup);
        eventBus.addListener(TradeworksDatagen::gatherData);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> TradeworksClient.init(eventBus));
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        for (RegistryObject<TableClothBlockItem> entry : TradeworksItems.BLOCK_ITEMS) {
            Item item = entry.get();
            // Create's tooltips: the item description and kinetic stats, like Create's own blocks
            TooltipModifier.REGISTRY.register(item, new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                    .andThen(TooltipModifier.mapNull(KineticStats.create(item))));
            // Every block is a table cloth: they all share its description
            ItemDescription.useKey(item, "block.create.table_cloth");
        }
    }
}
