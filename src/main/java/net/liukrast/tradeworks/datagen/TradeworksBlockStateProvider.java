package net.liukrast.tradeworks.datagen;

import com.simibubi.create.Create;
import com.simibubi.create.content.logistics.tableCloth.TableClothBlock;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.block.ShelfBlock;
import net.liukrast.tradeworks.block.SideShelfBlock;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class TradeworksBlockStateProvider extends BlockStateProvider {
    public TradeworksBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Tradeworks.CONSTANTS.getModId(), helper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (var shelf : TradeworksVariants.shelves()) {
            if (shelf.side()) sideShelf(shelf);
            else shelf(shelf);
        }
        DyeColor[] colours = DyeColor.values();
        for (int i = 0; i < colours.length; i++) {
            String colour = colours[i].getSerializedName();
            simpleBlock(TradeworksBlocks.INVERTED_TABLE_CLOTHS.get(i).get(), models()
                    .getBuilder(colour + "_inverted_table_cloth")
                    .parent(new ModelFile.UncheckedModelFile(Create.asResource("block/table_cloth/block")))
                    .renderType("cutout_mipped")
                    .texture("0", modLoc("block/inverted_table_cloth/" + colour)));
        }
    }

    private void shelf(TradeworksVariants.Shelf shelf) {
        String path = shelf.path(), name = shelf.name();
        getVariantBuilder(shelf.block().get()).forAllStatesExcept(state -> {
            boolean top = state.getValue(ShelfBlock.TOP);
            var axis = state.getValue(ShelfBlock.HORIZONTAL_AXIS);
            return ConfiguredModel.builder()
                    .modelFile(models().withExistingParent("block/" + path + "/" + name + (top ? "_top" : "_bottom"), modLoc("block/" + path + "/" + (top ? "top" : "bottom")))
                            .texture("0", modLoc("block/shelf/" + name))
                            .renderType(shelf.renderType())
                            .texture("particle", modLoc("block/shelf/" + name)))
                    .rotationY(axis == Direction.Axis.Z ? 0 : 90)
                    .build();
        }, TableClothBlock.HAS_BE);
    }

    private void sideShelf(TradeworksVariants.Shelf shelf) {
        String path = shelf.path(), name = shelf.name();
        getVariantBuilder(shelf.block().get()).forAllStatesExcept(state -> {
            var face = state.getValue(SideShelfBlock.HORIZONTAL_FACING);
            return ConfiguredModel.builder()
                    .modelFile(models().withExistingParent("block/" + path + "/" + name, modLoc("block/" + path))
                            .texture("0", modLoc("block/shelf/" + name))
                            .renderType(shelf.renderType())
                            .texture("particle", modLoc("block/shelf/" + name)))
                    .rotationY((int) ((face.toYRot() + 180) % 360))
                    .build();
        }, TableClothBlock.HAS_BE);
    }
}
