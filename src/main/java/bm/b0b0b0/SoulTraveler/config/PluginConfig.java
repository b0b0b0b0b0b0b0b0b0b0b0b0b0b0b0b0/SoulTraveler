package bm.b0b0b0.SoulTraveler.config;

import bm.b0b0b0.SoulTraveler.config.settings.GuiWandererSettings;
import bm.b0b0b0.SoulTraveler.config.settings.SoulTravelerSettings;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;

import java.util.Map;
import java.util.Optional;

public final class PluginConfig {

    private final ConfigurationLoader loader;

    public PluginConfig(ConfigurationLoader loader) {
        this.loader = loader;
    }

    public SoulTravelerSettings settings() {
        return loader.settings();
    }

    public GuiWandererSettings wandererGui() {
        return loader.wandererGui();
    }

    public String defaultLocale() {
        return loader.settings().defaultLocale;
    }

    public String openPermission() {
        return loader.settings().openPermission;
    }

    public String reloadPermission() {
        return loader.settings().reloadPermission;
    }

    public Optional<ShopItemDefinition> itemById(String id) {
        return loader.shopCatalog().byId(id);
    }

    public Map<String, ShopItemDefinition> items() {
        return loader.shopCatalog().items();
    }
}
