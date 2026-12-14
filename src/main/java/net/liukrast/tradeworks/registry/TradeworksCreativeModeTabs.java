package net.liukrast.tradeworks.registry;

import net.liukrast.tradeworks.Tradeworks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.ApiStatus;

public class TradeworksCreativeModeTabs {
    private static final DeferredRegister<CreativeModeTab> REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Tradeworks.CONSTANTS.getModId());

    public static final RegistryObject<CreativeModeTab> BASE_CREATIVE_TAB = REGISTER.register("base",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tradeworks"))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> new ItemStack(TradeworksBlocks.SHELVES.get(0).get()))
                    .displayItems((pars, out) -> {
                        TradeworksBlocks.INVERTED_TABLE_CLOTHS.forEach(block -> out.accept(block.get()));
                        TradeworksBlocks.SHELVES.forEach(block -> out.accept(block.get()));
                        out.accept(TradeworksBlocks.ANDESITE_SHELF.get());
                        out.accept(TradeworksBlocks.BRASS_SHELF.get());
                        out.accept(TradeworksBlocks.COPPER_SHELF.get());
                        TradeworksBlocks.METAL_SHELVES.forEach(block -> out.accept(block.get()));
                        out.accept(TradeworksBlocks.ANDESITE_METAL_SHELF.get());
                        out.accept(TradeworksBlocks.BRASS_METAL_SHELF.get());
                        out.accept(TradeworksBlocks.COPPER_METAL_SHELF.get());
                        TradeworksBlocks.SIDE_SHELVES.forEach(block -> out.accept(block.get()));
                        out.accept(TradeworksBlocks.ANDESITE_SIDE_SHELF.get());
                        out.accept(TradeworksBlocks.BRASS_SIDE_SHELF.get());
                        out.accept(TradeworksBlocks.COPPER_SIDE_SHELF.get());
                    })
                    .build());

    @ApiStatus.Internal
    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
