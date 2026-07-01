package bm.b0b0b0.SoulTraveler.service;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.economy.EconomyService;
import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import bm.b0b0b0.SoulTraveler.model.OfferSlotState;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class ShopService {

    public enum PurchaseResult {
        SUCCESS,
        INSUFFICIENT_FUNDS,
        INVENTORY_FULL,
        CURRENCY_UNAVAILABLE,
        ITEM_NOT_FOUND,
        ALREADY_PURCHASING
    }

    private final PluginConfig pluginConfig;
    private final DiscountService discountService;
    private final EconomyService economyService;
    private final MessageService messageService;
    private final ItemStackFactory itemStackFactory;
    private final ShopRotationService shopRotationService;

    public ShopService(
            PluginConfig pluginConfig,
            DiscountService discountService,
            EconomyService economyService,
            MessageService messageService,
            ItemStackFactory itemStackFactory,
            ShopRotationService shopRotationService
    ) {
        this.pluginConfig = pluginConfig;
        this.discountService = discountService;
        this.economyService = economyService;
        this.messageService = messageService;
        this.itemStackFactory = itemStackFactory;
        this.shopRotationService = shopRotationService;
    }

    public Map<Integer, OfferSlotState> createInitialStates() {
        List<Integer> slots = pluginConfig.wandererGui().offerSlots;
        Map<Integer, OfferSlotState> states = new HashMap<>();

        for (int index = 0; index < slots.size(); index++) {
            int slot = slots.get(index);
            String itemId = shopRotationService.itemIdForOfferIndex(index);
            states.put(slot, new OfferSlotState(itemId, 0, 0L, CurrencyType.VAULT, false));
        }
        return states;
    }

    public Optional<OfferSlotState> reveal(int slot, OfferSlotState current) {
        if (current.purchased() || current.purchasing()) {
            return Optional.empty();
        }
        if (current.itemId().isEmpty()) {
            return Optional.empty();
        }
        Optional<ShopItemDefinition> itemOptional = pluginConfig.itemById(current.itemId());
        if (itemOptional.isEmpty()) {
            return Optional.empty();
        }
        ShopItemDefinition item = itemOptional.get();
        int discount = discountService.rollPercent(item);
        long finalPrice = discountService.discountedPrice(item.basePrice(), discount);
        CurrencyType currency = economyService.resolveCurrency(item);
        return Optional.of(new OfferSlotState(item.id(), discount, finalPrice, currency, true));
    }

    public PurchaseResult purchase(Player player, OfferSlotState state) {
        if (state.purchased() || state.purchasing()) {
            return PurchaseResult.ALREADY_PURCHASING;
        }
        Optional<ShopItemDefinition> itemOptional = pluginConfig.itemById(state.itemId());
        if (itemOptional.isEmpty()) {
            return PurchaseResult.ITEM_NOT_FOUND;
        }
        if (!economyService.isCurrencyOperational(state.resolvedCurrency())) {
            return PurchaseResult.CURRENCY_UNAVAILABLE;
        }

        long price = state.finalPrice();
        if (!economyService.has(player, state.resolvedCurrency(), price)) {
            return PurchaseResult.INSUFFICIENT_FUNDS;
        }
        if (!economyService.withdraw(player, state.resolvedCurrency(), price)) {
            return PurchaseResult.INSUFFICIENT_FUNDS;
        }

        ShopItemDefinition item = itemOptional.get();
        ItemStack reward = itemStackFactory.create(item, messageService.localeFor(player));
        Map<Integer, ItemStack> leftovers = player.getInventory().addItem(reward);
        if (!leftovers.isEmpty()) {
            economyService.deposit(player, state.resolvedCurrency(), price);
            return PurchaseResult.INVENTORY_FULL;
        }
        return PurchaseResult.SUCCESS;
    }

    public Material parseMaterial(String name, Material fallback) {
        Material material = Material.matchMaterial(name);
        return material == null ? fallback : material;
    }
}
