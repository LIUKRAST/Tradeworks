package net.liukrast.tradeworks.datagen;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.Create;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class TradeworksRecipeProvider extends RecipeProvider {
    public TradeworksRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput output) {
        for (var shelf : TradeworksVariants.shelves()) {
            Block block = shelf.block().get();
            String id = shelf.block().getId().getPath();
            if (shelf.wood() == null) {
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(shelf.casing().get()), RecipeCategory.MISC, block, shelf.side() ? 2 : 1)
                        .unlockedBy("has_" + id, has(block))
                        .save(output, Tradeworks.CONSTANTS.id("stone_cutting/logistics/" + id));
            } else {
                String wood = shelf.wood().name();
                var builder = switch (shelf.kind()) {
                    case SHELF -> ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block, 2)
                            .pattern("AAA")
                            .pattern("ABA")
                            .define('A', item(wood + "_slab"))
                            .define('B', AllItems.ANDESITE_ALLOY);
                    case METAL_SHELF -> ShapedRecipeBuilder.shaped(RecipeCategory.MISC, block, 2)
                            .pattern(" C ")
                            .pattern("ABA")
                            .pattern("ABA")
                            .define('A', Items.CHAIN)
                            .define('B', item(wood + "_slab"))
                            .define('C', AllItems.ANDESITE_ALLOY);
                    case SIDE_SHELF -> ShapedRecipeBuilder.shaped(RecipeCategory.MISC, block, 2)
                            .pattern(" C ")
                            .pattern("ABA")
                            .pattern("ABA")
                            .define('A', Items.CHAIN)
                            .define('B', item(wood + "_stairs"))
                            .define('C', AllItems.ANDESITE_ALLOY);
                };
                builder.unlockedBy("has_" + id, has(block))
                        .save(output, Tradeworks.CONSTANTS.id("crafting/logistics/" + id));
            }
            // Shelves and metal shelves have always saved their clearing recipe under Create's namespace: kept so the ids do not change
            clear(output, block, id, shelf.side() ? Tradeworks.CONSTANTS.id("crafting/logistics/" + id + "_clear") : Create.asResource("crafting/logistics/" + id + "_clear"));
        }

        DyeColor[] colours = DyeColor.values();
        for (int i = 0; i < colours.length; i++) {
            Block block = TradeworksBlocks.INVERTED_TABLE_CLOTHS.get(i).get();
            String id = TradeworksBlocks.INVERTED_TABLE_CLOTHS.get(i).getId().getPath();
            var opposite = AllBlocks.TABLE_CLOTHS.get(colours[i]);
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(opposite), RecipeCategory.BUILDING_BLOCKS, block)
                    .unlockedBy("has_wool", has(ItemTags.WOOL))
                    .save(output, Tradeworks.CONSTANTS.id("crafting/logistics/" + id));
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(block), RecipeCategory.BUILDING_BLOCKS, opposite)
                    .unlockedBy("has_wool", has(ItemTags.WOOL))
                    .save(output, Tradeworks.CONSTANTS.id("crafting/logistics/" + opposite.getId().getPath()));
            clear(output, block, id, Tradeworks.CONSTANTS.id("crafting/logistics/" + id + "_clear"));
        }
    }

    private static void clear(RecipeOutput output, Block block, String id, ResourceLocation recipeId) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block)
                .requires(block)
                .unlockedBy("has_" + id, has(block))
                .save(output, recipeId);
    }

    private static Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
    }
}
