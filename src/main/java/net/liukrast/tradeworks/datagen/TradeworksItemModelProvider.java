package net.liukrast.tradeworks.datagen;

import com.simibubi.create.Create;
import net.liukrast.tradeworks.Tradeworks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;

public class TradeworksItemModelProvider extends ItemModelProvider {
    public TradeworksItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Tradeworks.CONSTANTS.getModId(), helper);
    }

    @Override
    protected void registerModels() {
        for (var shelf : TradeworksVariants.shelves()) {
            String path = shelf.path(), name = shelf.name();
            withExistingParent(name + "_" + path, modLoc(shelf.side() ? "block/" + path : "block/" + path + "/top"))
                    .texture("0", modLoc("block/shelf/" + name));
        }
        for (DyeColor colour : DyeColor.values()) {
            String name = colour.getSerializedName();
            getBuilder(name + "_inverted_table_cloth")
                    .parent(new ModelFile.UncheckedModelFile(Create.asResource("block/table_cloth/item")))
                    .texture("0", modLoc("block/inverted_table_cloth/" + name));
        }
    }
}
