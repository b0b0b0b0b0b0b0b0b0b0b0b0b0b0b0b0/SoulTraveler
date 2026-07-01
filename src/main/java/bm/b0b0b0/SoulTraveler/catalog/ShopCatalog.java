package bm.b0b0b0.SoulTraveler.catalog;

import bm.b0b0b0.SoulTraveler.config.settings.ShopItemSettings;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class ShopCatalog {

    private Map<String, ShopItemDefinition> items = Map.of();

    public void load() {
        Map<String, ShopItemDefinition> loaded = new LinkedHashMap<>();
        for (Map.Entry<String, ShopItemSettings> entry : DefaultShopCatalog.create().entrySet()) {
            loaded.put(entry.getKey(), entry.getValue().toDefinition(entry.getKey()));
        }
        items = Map.copyOf(loaded);
    }

    public Map<String, ShopItemDefinition> items() {
        return items;
    }

    public Optional<ShopItemDefinition> byId(String id) {
        return Optional.ofNullable(items.get(id));
    }
}
