package bm.b0b0b0.SoulTraveler.gui;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.config.settings.GuiWandererSettings;
import bm.b0b0b0.SoulTraveler.economy.EconomyService;
import bm.b0b0b0.SoulTraveler.model.OfferSlotState;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;
import bm.b0b0b0.SoulTraveler.service.DurationFormatter;
import bm.b0b0b0.SoulTraveler.service.ItemStackFactory;
import bm.b0b0b0.SoulTraveler.service.MessageService;
import bm.b0b0b0.SoulTraveler.service.ShopRotationService;
import bm.b0b0b0.SoulTraveler.service.ShopService;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class WandererShopMenu implements InventoryHolder {

    private final Player viewer;
    private final PluginConfig pluginConfig;
    private final ShopService shopService;
    private final MessageService messageService;
    private final EconomyService economyService;
    private final ItemStackFactory itemStackFactory;
    private final ShopRotationService shopRotationService;
    private final DurationFormatter durationFormatter;
    private final MessageService.PlayerLocale locale;
    private final Inventory inventory;
    private final Map<Integer, OfferSlotState> slotStates;
    private final int infoSlot;

    public WandererShopMenu(
            Player viewer,
            PluginConfig pluginConfig,
            ShopService shopService,
            MessageService messageService,
            EconomyService economyService,
            ItemStackFactory itemStackFactory,
            ShopRotationService shopRotationService,
            DurationFormatter durationFormatter
    ) {
        this.viewer = viewer;
        this.pluginConfig = pluginConfig;
        this.shopService = shopService;
        this.messageService = messageService;
        this.economyService = economyService;
        this.itemStackFactory = itemStackFactory;
        this.shopRotationService = shopRotationService;
        this.durationFormatter = durationFormatter;
        this.locale = messageService.localeFor(viewer);
        this.slotStates = shopService.createInitialStates();
        this.infoSlot = pluginConfig.wandererGui().infoSlot;

        GuiWandererSettings gui = pluginConfig.wandererGui();
        Component title = messageService.component(locale, "gui.wanderer.title");
        this.inventory = Bukkit.createInventory(this, gui.size, title);
        render();
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public Player viewer() {
        return viewer;
    }

    public boolean isOfferSlot(int slot) {
        return slotStates.containsKey(slot);
    }

    public boolean isInfoSlot(int slot) {
        return slot == infoSlot;
    }

    public OfferSlotState slotState(int slot) {
        return slotStates.get(slot);
    }

    public void onRotationChanged() {
        slotStates.clear();
        slotStates.putAll(shopService.createInitialStates());
        render();
        viewer.sendMessage(messageService.component(locale, "messages.rotation_refreshed"));
    }

    public void refreshInfoSlot() {
        renderInfoSlot();
    }

    public void handleOfferClick(int slot) {
        OfferSlotState current = slotStates.get(slot);
        if (current == null || current.purchased() || current.purchasing()) {
            return;
        }
        if (!current.revealed()) {
            Optional<OfferSlotState> revealed = shopService.reveal(slot, current);
            revealed.ifPresent(state -> {
                slotStates.put(slot, state);
                renderOfferSlot(slot, state);
            });
            return;
        }

        slotStates.put(slot, current.withPurchasing());
        ShopService.PurchaseResult result = shopService.purchase(viewer, current);
        switch (result) {
            case SUCCESS -> {
                OfferSlotState purchased = current.asPurchased();
                slotStates.put(slot, purchased);
                renderOfferSlot(slot, purchased);
                viewer.sendMessage(messageService.component(locale, "messages.purchase_success", pricePlaceholders(current)));
            }
            case ALREADY_PURCHASING -> slotStates.put(slot, current.withoutPurchasing());
            case INSUFFICIENT_FUNDS -> {
                slotStates.put(slot, current.withoutPurchasing());
                viewer.sendMessage(messageService.component(
                        locale,
                        "messages.insufficient_funds",
                        pricePlaceholders(current)
                ));
            }
            case INVENTORY_FULL -> {
                slotStates.put(slot, current.withoutPurchasing());
                viewer.sendMessage(messageService.component(locale, "messages.inventory_full"));
            }
            case CURRENCY_UNAVAILABLE -> {
                slotStates.put(slot, current.withoutPurchasing());
                viewer.sendMessage(messageService.component(locale, "messages.currency_unavailable"));
            }
            case ITEM_NOT_FOUND -> {
                slotStates.put(slot, current.withoutPurchasing());
                viewer.sendMessage(messageService.component(locale, "messages.item_not_found"));
            }
        }
    }

    private Map<String, String> pricePlaceholders(OfferSlotState state) {
        Optional<ShopItemDefinition> itemOptional = pluginConfig.itemById(state.itemId());
        double basePrice = itemOptional.map(ShopItemDefinition::basePrice).orElse(0.0);
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("old_price", economyService.format(state.resolvedCurrency(), basePrice));
        placeholders.put("new_price", economyService.format(state.resolvedCurrency(), state.finalPrice()));
        placeholders.put("discount", String.valueOf(state.discountPercent()));
        placeholders.put("item", messageService.string(locale, "shop.items." + state.itemId() + ".name"));
        return placeholders;
    }

    private Map<String, String> infoPlaceholders() {
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("time_remaining", durationFormatter.formatRemaining(shopRotationService.millisUntilRotation(), locale));
        return placeholders;
    }

    private void render() {
        inventory.clear();
        GuiWandererSettings gui = pluginConfig.wandererGui();
        Material filler = shopService.parseMaterial(gui.fillerMaterial, Material.BLACK_STAINED_GLASS_PANE);
        ItemStack fillerItem = decorativePane(filler, "gui.wanderer.filler.name", "gui.wanderer.filler.lore", Map.of());

        for (int slot = 0; slot < inventory.getSize(); slot++) {
            if (slot == infoSlot) {
                continue;
            }
            if (slotStates.containsKey(slot)) {
                renderOfferSlot(slot, slotStates.get(slot));
            } else {
                inventory.setItem(slot, fillerItem);
            }
        }
        renderInfoSlot();
    }

    private void renderInfoSlot() {
        GuiWandererSettings gui = pluginConfig.wandererGui();
        Material material = shopService.parseMaterial(gui.infoMaterial, Material.SOUL_LANTERN);
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            Map<String, String> placeholders = infoPlaceholders();
            meta.displayName(messageService.component(locale, "gui.wanderer.info.name", placeholders));
            meta.lore(messageService.componentList(locale, "gui.wanderer.info.lore", placeholders));
            meta.setEnchantmentGlintOverride(true);
            item.setItemMeta(meta);
        }
        inventory.setItem(infoSlot, item);
    }

    private void renderOfferSlot(int slot, OfferSlotState state) {
        if (state.purchased()) {
            GuiWandererSettings gui = pluginConfig.wandererGui();
            Material sold = shopService.parseMaterial(gui.soldMaterial, Material.GRAY_STAINED_GLASS_PANE);
            inventory.setItem(slot, decorativePane(sold, "gui.wanderer.sold.name", "gui.wanderer.sold.lore", Map.of()));
            return;
        }
        if (!state.revealed()) {
            GuiWandererSettings gui = pluginConfig.wandererGui();
            Material glass = shopService.parseMaterial(gui.glassMaterial, Material.PURPLE_STAINED_GLASS_PANE);
            inventory.setItem(slot, decorativePane(glass, "gui.wanderer.glass.name", "gui.wanderer.glass.lore", Map.of()));
            return;
        }

        Optional<ShopItemDefinition> itemOptional = pluginConfig.itemById(state.itemId());
        if (itemOptional.isEmpty()) {
            return;
        }

        ShopItemDefinition item = itemOptional.get();
        ItemStack display = itemStackFactory.create(item, locale);
        ItemMeta meta = display.getItemMeta();
        if (meta == null) {
            inventory.setItem(slot, display);
            return;
        }

        Map<String, String> placeholders = pricePlaceholders(state);
        List<Component> lore = new ArrayList<>(meta.lore() == null ? 0 : meta.lore().size());
        if (meta.lore() != null) {
            lore.addAll(meta.lore());
        }
        lore.addAll(messageService.componentList(locale, "gui.wanderer.revealed.lore", placeholders));
        meta.lore(lore);
        display.setItemMeta(meta);
        inventory.setItem(slot, display);
    }

    private ItemStack decorativePane(Material material, String namePath, String lorePath, Map<String, String> placeholders) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(messageService.component(locale, namePath));
            meta.lore(messageService.componentList(locale, lorePath, placeholders));
            item.setItemMeta(meta);
        }
        return item;
    }
}
