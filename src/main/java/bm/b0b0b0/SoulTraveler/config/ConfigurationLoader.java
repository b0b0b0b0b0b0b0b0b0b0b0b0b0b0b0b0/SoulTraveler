package bm.b0b0b0.SoulTraveler.config;

import bm.b0b0b0.SoulTraveler.catalog.ShopCatalog;
import bm.b0b0b0.SoulTraveler.config.settings.GuiWandererSettings;
import bm.b0b0b0.SoulTraveler.config.settings.SoulTravelerSettings;
import org.bukkit.plugin.java.JavaPlugin;

import java.nio.file.Path;

public final class ConfigurationLoader {

    private final JavaPlugin plugin;
    private SoulTravelerSettings settings;
    private GuiWandererSettings wandererGui;
    private ShopCatalog shopCatalog;

    public ConfigurationLoader(JavaPlugin plugin) {
        this.plugin = plugin;
        this.shopCatalog = new ShopCatalog();
    }

    public void load() {
        Path dataFolder = plugin.getDataFolder().toPath();
        Path guiFolder = dataFolder.resolve("gui");

        try {
            java.nio.file.Files.createDirectories(guiFolder);
        } catch (java.io.IOException exception) {
            plugin.getLogger().severe("Не удалось создать папку gui: " + exception.getMessage());
        }

        settings = new SoulTravelerSettings(dataFolder.resolve("config.yml"));
        settings.reload();

        wandererGui = new GuiWandererSettings(guiFolder.resolve("wanderer.yml"));
        wandererGui.reload();

        shopCatalog.load();
    }

    public SoulTravelerSettings settings() {
        return settings;
    }

    public GuiWandererSettings wandererGui() {
        return wandererGui;
    }

    public ShopCatalog shopCatalog() {
        return shopCatalog;
    }
}
