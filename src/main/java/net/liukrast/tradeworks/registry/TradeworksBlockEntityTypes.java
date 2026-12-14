package net.liukrast.tradeworks.registry;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockEntity;
import com.simibubi.create.content.logistics.tableCloth.TableClothRenderer;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.block.ShelfRenderer;
import net.liukrast.tradeworks.block.SideShelfBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Supplier;

public class TradeworksBlockEntityTypes {
    private TradeworksBlockEntityTypes() {}

    private static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Tradeworks.CONSTANTS.getModId());

    public static final RegistryObject<BlockEntityType<TableClothBlockEntity>> TABLE_CLOTH = register("table_cloth",
            TableClothBlockEntity::new, () -> blocks(TradeworksBlocks.INVERTED_TABLE_CLOTHS));

    public static final RegistryObject<BlockEntityType<SideShelfBlockEntity>> SHELF = register("shelf",
            SideShelfBlockEntity::new, () -> TradeworksBlocks.allShelves().map(RegistryObject::get).toArray(Block[]::new));

    private interface Factory<T extends TableClothBlockEntity> {
        T create(BlockEntityType<?> type, net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state);
    }

    private static <T extends TableClothBlockEntity> RegistryObject<BlockEntityType<T>> register(String name, Factory<T> factory, Supplier<Block[]> blocks) {
        return REGISTER.register(name, () -> {
            @SuppressWarnings("unchecked")
            BlockEntityType<T>[] type = new BlockEntityType[1];
            type[0] = BlockEntityType.Builder.of((pos, state) -> factory.create(type[0], pos, state), blocks.get()).build(null);
            return type[0];
        });
    }

    private static Block[] blocks(List<? extends RegistryObject<? extends Block>> list) {
        return list.stream().map(RegistryObject::get).toArray(Block[]::new);
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(TABLE_CLOTH.get(), TableClothRenderer::new);
        event.registerBlockEntityRenderer(SHELF.get(), ShelfRenderer::new);
    }
}
