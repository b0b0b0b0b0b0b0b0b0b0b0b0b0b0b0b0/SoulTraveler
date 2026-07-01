package bm.b0b0b0.SoulTraveler.lang;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LangLoader {

    private final JavaPlugin plugin;
    private final Map<String, YamlConfiguration> locales = new HashMap<>();

    public LangLoader(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void load() {
        locales.clear();
        Path langFolder = plugin.getDataFolder().toPath().resolve("lang");
        try {
            Files.createDirectories(langFolder);
        } catch (IOException exception) {
            plugin.getLogger().severe("Не удалось создать папку lang: " + exception.getMessage());
            return;
        }

        for (String locale : List.of("ru", "en")) {
            Path target = langFolder.resolve(locale + ".yml");
            if (!Files.exists(target)) {
                copyDefault(locale, target);
            }
            locales.put(locale, YamlConfiguration.loadConfiguration(target.toFile()));
        }
    }

    public YamlConfiguration locale(String locale) {
        YamlConfiguration configuration = locales.get(locale);
        if (configuration != null) {
            return configuration;
        }
        YamlConfiguration fallback = locales.get("ru");
        return fallback == null ? new YamlConfiguration() : fallback;
    }

    private void copyDefault(String locale, Path target) {
        String resourcePath = "lang/" + locale + ".yml";
        try (InputStream stream = plugin.getResource(resourcePath)) {
            if (stream == null) {
                plugin.getLogger().warning("Нет ресурса " + resourcePath);
                return;
            }
            Files.copy(stream, target);
        } catch (IOException exception) {
            plugin.getLogger().severe("Не удалось скопировать " + resourcePath + ": " + exception.getMessage());
        }
    }
}
