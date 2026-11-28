package net.liukrast.tradeworks;

import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.liukrast.constants.Constants;
import net.liukrast.tradeworks.datagen.TradeworksDatagen;
import net.liukrast.tradeworks.registry.TradeworksBlockEntityTypes;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.liukrast.tradeworks.registry.TradeworksCreativeModeTabs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Tradeworks.MOD_ID)
public class Tradeworks {
    public static final String MOD_ID = "tradeworks";
    public static final Constants CONSTANTS = Constants.of(MOD_ID);

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MOD_ID)
            .defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
            .setTooltipModifierFactory(item ->
                    new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                            .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
            );

    public Tradeworks(IEventBus eventBus, ModContainer modContainer) {
        REGISTRATE.registerEventListeners(eventBus);
        TradeworksBlocks.register();
        TradeworksBlockEntityTypes.register();
        TradeworksCreativeModeTabs.register(eventBus);
        eventBus.addListener(EventPriority.HIGHEST, TradeworksDatagen::gatherDataHighPriority);
    }
}
