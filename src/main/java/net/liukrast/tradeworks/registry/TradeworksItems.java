package net.liukrast.tradeworks.registry;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockItem;
import net.liukrast.tradeworks.Tradeworks;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class TradeworksItems {
    private TradeworksItems() {}

    private static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, Tradeworks.CONSTANTS.getModId());

    /**
     * The block item of every block, in registration order
     */
    public static final List<RegistryObject<TableClothBlockItem>> BLOCK_ITEMS = TradeworksBlocks.all()
            .map(TradeworksItems::blockItem)
            .toList();

    private static RegistryObject<TableClothBlockItem> blockItem(RegistryObject<? extends Block> block) {
        return REGISTER.register(block.getId().getPath(), () -> new TableClothBlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
