package net.liukrast.tradeworks.registry;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockItem;
import net.liukrast.tradeworks.Tradeworks;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class TradeworksItems {
    private TradeworksItems() {}

    private static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(Tradeworks.CONSTANTS.getModId());

    /**
     * The block item of every block, in registration order
     */
    public static final List<DeferredItem<TableClothBlockItem>> BLOCK_ITEMS = TradeworksBlocks.all()
            .map(TradeworksItems::blockItem)
            .toList();

    private static DeferredItem<TableClothBlockItem> blockItem(DeferredBlock<? extends Block> block) {
        return REGISTER.register(block.getId().getPath(), () -> new TableClothBlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
