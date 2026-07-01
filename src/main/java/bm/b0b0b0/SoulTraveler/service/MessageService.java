package bm.b0b0b0.SoulTraveler.service;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.lang.LangLoader;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class MessageService {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private final PluginConfig pluginConfig;
    private final LangLoader langLoader;

    public MessageService(PluginConfig pluginConfig, LangLoader langLoader) {
        this.pluginConfig = pluginConfig;
        this.langLoader = langLoader;
    }

    public void reload() {
    }

    public Component component(PlayerLocale player, String path) {
        return component(player, path, Map.of());
    }

    public Component component(PlayerLocale player, String path, Map<String, String> placeholders) {
        String raw = string(player, path, placeholders);
        return MINI_MESSAGE.deserialize(raw);
    }

    public List<Component> componentList(PlayerLocale player, String path, Map<String, String> placeholders) {
        List<String> lines = stringList(player, path);
        List<Component> result = new ArrayList<>(lines.size());
        for (String line : lines) {
            String replaced = applyPlaceholders(line, placeholders);
            result.add(MINI_MESSAGE.deserialize(replaced));
        }
        return result;
    }

    public String string(PlayerLocale player, String path) {
        return string(player, path, Map.of());
    }

    public String string(PlayerLocale player, String path, Map<String, String> placeholders) {
        YamlConfiguration locale = langLoader.locale(player.locale());
        String value = locale.getString(path);
        if (value == null) {
            YamlConfiguration fallback = langLoader.locale(pluginConfig.defaultLocale());
            value = fallback.getString(path, path);
        }
        return applyPlaceholders(value, placeholders);
    }

    public List<String> stringList(PlayerLocale player, String path) {
        YamlConfiguration locale = langLoader.locale(player.locale());
        List<String> lines = locale.getStringList(path);
        if (lines.isEmpty()) {
            YamlConfiguration fallback = langLoader.locale(pluginConfig.defaultLocale());
            lines = fallback.getStringList(path);
        }
        return lines;
    }

    private String applyPlaceholders(String input, Map<String, String> placeholders) {
        String result = input;
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result = result.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return result;
    }

    public PlayerLocale localeFor(Player player) {
        String tag = player.locale().toLanguageTag();
        if (tag != null && tag.toLowerCase().startsWith("ru")) {
            return new PlayerLocale("ru");
        }
        if (tag != null && tag.toLowerCase().startsWith("en")) {
            return new PlayerLocale("en");
        }
        return new PlayerLocale(pluginConfig.defaultLocale());
    }

    public record PlayerLocale(String locale) {
    }
}
