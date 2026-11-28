package net.liukrast.tradeworks.datagen;

import com.google.gson.JsonElement;
import com.simibubi.create.foundation.utility.FilesHelper;
import net.liukrast.tradeworks.Tradeworks;
import net.liukrast.tradeworks.registry.TradeworksBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class TradeworksLanguageProvider extends LanguageProvider {
    public TradeworksLanguageProvider(PackOutput output) {
        super(output, Tradeworks.CONSTANTS.getModId(), "en_us");
    }

    @Override
    protected void addTranslations() {
        TradeworksBlocks.all().forEach(block -> addBlock(block, englishName(block.getId().getPath())));
        addDefaults("interface");
        addDefaults("tooltips");
    }

    /**
     * {@code oak_metal_shelf} becomes {@code Oak Metal Shelf}
     */
    private static String englishName(String id) {
        return Arrays.stream(id.toLowerCase(Locale.ROOT).split("_"))
                .map(StringUtils::capitalize)
                .collect(Collectors.joining(" "));
    }

    private void addDefaults(String fileName) {
        String path = "assets/tradeworks/lang/default/" + fileName + ".json";
        JsonElement json = FilesHelper.loadJsonResource(path);
        if (json == null)
            throw new IllegalStateException(String.format("Could not find default lang file: %s", path));
        for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet())
            add(entry.getKey(), entry.getValue().getAsString());
    }
}
