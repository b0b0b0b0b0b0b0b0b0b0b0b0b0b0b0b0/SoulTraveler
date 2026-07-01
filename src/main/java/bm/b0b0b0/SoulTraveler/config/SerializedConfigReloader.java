package bm.b0b0b0.SoulTraveler.config;

import bm.b0b0b0.SoulTraveler.lang.LangLoader;
import bm.b0b0b0.SoulTraveler.service.MessageService;
import org.bukkit.plugin.java.JavaPlugin;

public final class SerializedConfigReloader {

    private final JavaPlugin plugin;
    private final ConfigurationLoader configurationLoader;
    private final LangLoader langLoader;
    private final MessageService messageService;

    public SerializedConfigReloader(
            JavaPlugin plugin,
            ConfigurationLoader configurationLoader,
            LangLoader langLoader,
            MessageService messageService
    ) {
        this.plugin = plugin;
        this.configurationLoader = configurationLoader;
        this.langLoader = langLoader;
        this.messageService = messageService;
    }

    public void reload() {
        configurationLoader.load();
        langLoader.load();
        messageService.reload();
        plugin.getLogger().info("Конфигурация SoulTraveler перезагружена.");
    }
}
