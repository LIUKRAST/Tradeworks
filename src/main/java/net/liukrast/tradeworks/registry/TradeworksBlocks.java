package net.liukrast.tradeworks.registry;

import com.simibubi.create.AllBlocks;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.block.MetalShelfBlock;
import net.liukrast.tradeworks.block.ShelfBlock;
import net.liukrast.tradeworks.block.SideShelfBlock;
import net.liukrast.tradeworks.block.TableClothBlockImpl;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class TradeworksBlocks {
    private TradeworksBlocks() {}

    private static final DeferredRegister<Block> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, Tradeworks.CONSTANTS.getModId());

    // Avoid using custom wood types. We have wood-good compatibility for that!!
    public static final List<WoodType> WOOD_TYPES = List.of(
            WoodType.OAK, WoodType.SPRUCE, WoodType.BIRCH, WoodType.ACACIA, WoodType.CHERRY, WoodType.JUNGLE, WoodType.DARK_OAK, WoodType.CRIMSON, WoodType.WARPED, WoodType.MANGROVE, WoodType.BAMBOO
    );

    /**
     * The casing each metal variant is cut from, in registration order
     */
    public static final List<Casing> CASINGS = List.of(
            new Casing("andesite", AllBlocks.ANDESITE_CASING::get),
            new Casing("brass", AllBlocks.BRASS_CASING::get),
            new Casing("copper", AllBlocks.COPPER_CASING::get)
    );

    public record Casing(String name, Supplier<? extends Block> block) {}

    public static final List<RegistryObject<ShelfBlock>> SHELVES = wood("shelf", (p, type) -> new ShelfBlock(p, type), p -> p);

    public static final RegistryObject<ShelfBlock> ANDESITE_SHELF = casing(0, "shelf", ShelfBlock::new, p -> p);
    public static final RegistryObject<ShelfBlock> BRASS_SHELF = casing(1, "shelf", ShelfBlock::new, p -> p);
    public static final RegistryObject<ShelfBlock> COPPER_SHELF = casing(2, "shelf", ShelfBlock::new, p -> p);

    public static final List<RegistryObject<MetalShelfBlock>> METAL_SHELVES = wood("metal_shelf", (p, type) -> new MetalShelfBlock(p, type),
            p -> p.noOcclusion().isSuffocating((blockState, blockGetter, blockPos) -> false).isViewBlocking((blockState, blockGetter, blockPos) -> false));

    public static final RegistryObject<MetalShelfBlock> ANDESITE_METAL_SHELF = casing(0, "metal_shelf", MetalShelfBlock::new, p -> p);
    public static final RegistryObject<MetalShelfBlock> BRASS_METAL_SHELF = casing(1, "metal_shelf", MetalShelfBlock::new, p -> p);
    public static final RegistryObject<MetalShelfBlock> COPPER_METAL_SHELF = casing(2, "metal_shelf", MetalShelfBlock::new, p -> p);

    public static final List<RegistryObject<SideShelfBlock>> SIDE_SHELVES = wood("side_shelf", (p, type) -> new SideShelfBlock(p, type), p -> p);

    public static final RegistryObject<SideShelfBlock> ANDESITE_SIDE_SHELF = casing(0, "side_shelf", SideShelfBlock::new, p -> p);
    public static final RegistryObject<SideShelfBlock> BRASS_SIDE_SHELF = casing(1, "side_shelf", SideShelfBlock::new, p -> p);
    public static final RegistryObject<SideShelfBlock> COPPER_SIDE_SHELF = casing(2, "side_shelf", SideShelfBlock::new, p -> p);

    /**
     * One per dye colour, in {@link DyeColor} order
     */
    public static final List<RegistryObject<TableClothBlockImpl>> INVERTED_TABLE_CLOTHS = Arrays.stream(DyeColor.values())
            .map(colour -> REGISTER.<TableClothBlockImpl>register(colour.getSerializedName() + "_inverted_table_cloth",
                    () -> new TableClothBlockImpl(BlockBehaviour.Properties.copy(Blocks.BLACK_CARPET).mapColor(colour), colour)))
            .toList();

    private interface ShelfFactory<B extends Block> {
        B create(BlockBehaviour.Properties properties, String name);
    }

    private static <B extends Block> List<RegistryObject<B>> wood(String suffix, ShelfFactory<B> factory, Function<BlockBehaviour.Properties, BlockBehaviour.Properties> properties) {
        return WOOD_TYPES.stream()
                .map(type -> REGISTER.register(type.name() + "_" + suffix,
                        () -> factory.create(properties.apply(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)), type.name())))
                .toList();
    }

    private static <B extends Block> RegistryObject<B> casing(int index, String suffix, ShelfFactory<B> factory, Function<BlockBehaviour.Properties, BlockBehaviour.Properties> properties) {
        Casing casing = CASINGS.get(index);
        return REGISTER.register(casing.name() + "_" + suffix,
                () -> factory.create(properties.apply(BlockBehaviour.Properties.copy(casing.block().get())), casing.name()));
    }

    /**
     * @return every shelf, metal shelf and side shelf, in registration order
     */
    public static Stream<RegistryObject<? extends Block>> allShelves() {
        return Stream.of(
                SHELVES.stream(), Stream.of(ANDESITE_SHELF, BRASS_SHELF, COPPER_SHELF),
                METAL_SHELVES.stream(), Stream.of(ANDESITE_METAL_SHELF, BRASS_METAL_SHELF, COPPER_METAL_SHELF),
                SIDE_SHELVES.stream(), Stream.of(ANDESITE_SIDE_SHELF, BRASS_SIDE_SHELF, COPPER_SIDE_SHELF)
        ).flatMap(s -> s);
    }

    /**
     * @return every block of the mod, in registration order
     */
    public static Stream<RegistryObject<? extends Block>> all() {
        return Stream.concat(allShelves(), INVERTED_TABLE_CLOTHS.stream());
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
