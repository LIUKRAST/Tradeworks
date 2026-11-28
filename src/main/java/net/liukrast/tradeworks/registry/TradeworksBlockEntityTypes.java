package net.liukrast.tradeworks.registry;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockEntity;
import com.simibubi.create.content.logistics.tableCloth.TableClothRenderer;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.block.ShelfRenderer;
import net.liukrast.tradeworks.block.SideShelfBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class TradeworksBlockEntityTypes {
    private TradeworksBlockEntityTypes() {}

    private static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Tradeworks.CONSTANTS.getModId());

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TableClothBlockEntity>> TABLE_CLOTH = register("table_cloth",
            TableClothBlockEntity::new, () -> blocks(TradeworksBlocks.INVERTED_TABLE_CLOTHS));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SideShelfBlockEntity>> SHELF = register("shelf",
            SideShelfBlockEntity::new, () -> TradeworksBlocks.allShelves().map(DeferredBlock::get).toArray(Block[]::new));

    private interface Factory<T extends TableClothBlockEntity> {
        T create(BlockEntityType<?> type, net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state);
    }

    private static <T extends TableClothBlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String name, Factory<T> factory, Supplier<Block[]> blocks) {
        return REGISTER.register(name, holder -> {
            @SuppressWarnings("unchecked")
            BlockEntityType<T>[] type = new BlockEntityType[1];
            type[0] = BlockEntityType.Builder.of((pos, state) -> factory.create(type[0], pos, state), blocks.get()).build(null);
            return type[0];
        });
    }

    private static Block[] blocks(List<? extends DeferredBlock<? extends Block>> list) {
        return list.stream().map(DeferredBlock::get).toArray(Block[]::new);
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(TABLE_CLOTH.get(), TableClothRenderer::new);
        event.registerBlockEntityRenderer(SHELF.get(), ShelfRenderer::new);
    }
}
