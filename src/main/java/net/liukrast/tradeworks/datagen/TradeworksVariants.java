package net.liukrast.tradeworks.datagen;

import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Every shelf with what datagen needs to know about it, in registration order
 */
final class TradeworksVariants {
    private TradeworksVariants() {}

    enum Kind { SHELF, METAL_SHELF, SIDE_SHELF }

    /**
     * @param name     the wood or casing name, also the texture name
     * @param wood     the wood type, or {@code null} for casing variants
     * @param casing   the casing the variant is cut from, or {@code null} for wood variants
     */
    record Shelf(DeferredBlock<? extends Block> block, Kind kind, String name, WoodType wood, Supplier<? extends Block> casing) {
        String path() {
            return switch (kind) {
                case SHELF -> "shelf";
                case METAL_SHELF -> "metal_shelf";
                case SIDE_SHELF -> "side_shelf";
            };
        }

        String renderType() {
            return kind == Kind.SHELF && wood != null ? "solid" : "cutout";
        }

        boolean side() {
            return kind == Kind.SIDE_SHELF;
        }
    }

    static List<Shelf> shelves() {
        List<Shelf> list = new ArrayList<>();
        add(list, Kind.SHELF, TradeworksBlocks.SHELVES, List.of(TradeworksBlocks.ANDESITE_SHELF, TradeworksBlocks.BRASS_SHELF, TradeworksBlocks.COPPER_SHELF));
        add(list, Kind.METAL_SHELF, TradeworksBlocks.METAL_SHELVES, List.of(TradeworksBlocks.ANDESITE_METAL_SHELF, TradeworksBlocks.BRASS_METAL_SHELF, TradeworksBlocks.COPPER_METAL_SHELF));
        add(list, Kind.SIDE_SHELF, TradeworksBlocks.SIDE_SHELVES, List.of(TradeworksBlocks.ANDESITE_SIDE_SHELF, TradeworksBlocks.BRASS_SIDE_SHELF, TradeworksBlocks.COPPER_SIDE_SHELF));
        return list;
    }

    private static void add(List<Shelf> list, Kind kind, List<? extends DeferredBlock<? extends Block>> wood, List<? extends DeferredBlock<? extends Block>> casings) {
        for (int i = 0; i < wood.size(); i++) {
            WoodType type = TradeworksBlocks.WOOD_TYPES.get(i);
            list.add(new Shelf(wood.get(i), kind, type.name(), type, null));
        }
        for (int i = 0; i < casings.size(); i++) {
            var casing = TradeworksBlocks.CASINGS.get(i);
            list.add(new Shelf(casings.get(i), kind, casing.name(), null, casing.block()));
        }
    }
}
