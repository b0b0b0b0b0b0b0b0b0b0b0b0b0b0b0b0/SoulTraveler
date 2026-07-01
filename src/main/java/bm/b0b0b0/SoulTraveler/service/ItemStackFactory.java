package bm.b0b0b0.SoulTraveler.service;

import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;

public final class ItemStackFactory {

    private final MessageService messageService;

    public ItemStackFactory(MessageService messageService) {
        this.messageService = messageService;
    }

    public ItemStack create(ShopItemDefinition item, MessageService.PlayerLocale locale) {
        ItemStack stack = createPlain(item);
        ItemMeta meta = stack.getItemMeta();
        if (meta == null) {
            return stack;
        }

        String basePath = "shop.items." + item.id();
        meta.displayName(messageService.component(locale, basePath + ".name"));
        List<Component> description = messageService.componentList(locale, basePath + ".description", Map.of());
        if (!description.isEmpty()) {
            meta.lore(description);
        }
        stack.setItemMeta(meta);
        return stack;
    }

    private ItemStack createPlain(ShopItemDefinition item) {
        Material material = Material.matchMaterial(item.material());
        if (material == null) {
            material = Material.STONE;
        }
        return new ItemStack(material, Math.max(1, item.amount()));
    }
}
