package bm.b0b0b0.SoulTraveler.gui;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.economy.EconomyService;
import bm.b0b0b0.SoulTraveler.service.DurationFormatter;
import bm.b0b0b0.SoulTraveler.service.ItemStackFactory;
import bm.b0b0b0.SoulTraveler.service.MessageService;
import bm.b0b0b0.SoulTraveler.service.ShopRotationService;
import bm.b0b0b0.SoulTraveler.service.ShopService;
import org.bukkit.entity.Player;

public final class WandererGuiFactory {

    private final PluginConfig pluginConfig;
    private final ShopService shopService;
    private final MessageService messageService;
    private final EconomyService economyService;
    private final ItemStackFactory itemStackFactory;
    private final ShopRotationService shopRotationService;
    private final DurationFormatter durationFormatter;

    public WandererGuiFactory(
            PluginConfig pluginConfig,
            ShopService shopService,
            MessageService messageService,
            EconomyService economyService,
            ItemStackFactory itemStackFactory,
            ShopRotationService shopRotationService,
            DurationFormatter durationFormatter
    ) {
        this.pluginConfig = pluginConfig;
        this.shopService = shopService;
        this.messageService = messageService;
        this.economyService = economyService;
        this.itemStackFactory = itemStackFactory;
        this.shopRotationService = shopRotationService;
        this.durationFormatter = durationFormatter;
    }

    public void open(Player player) {
        WandererShopMenu menu = new WandererShopMenu(
                player,
                pluginConfig,
                shopService,
                messageService,
                economyService,
                itemStackFactory,
                shopRotationService,
                durationFormatter
        );
        shopRotationService.registerOpenMenu(menu);
        player.openInventory(menu.getInventory());
    }
}
