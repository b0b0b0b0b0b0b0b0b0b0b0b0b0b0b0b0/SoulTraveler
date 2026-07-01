package bm.b0b0b0.SoulTraveler.listener;

import bm.b0b0b0.SoulTraveler.gui.WandererShopMenu;
import bm.b0b0b0.SoulTraveler.service.ShopRotationService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public final class WandererGuiListener implements Listener {

    private final ShopRotationService shopRotationService;

    public WandererGuiListener(ShopRotationService shopRotationService) {
        this.shopRotationService = shopRotationService;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder(false) instanceof WandererShopMenu menu)) {
            return;
        }
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player) || !player.equals(menu.viewer())) {
            return;
        }
        if (event.getClickedInventory() == null) {
            return;
        }
        if (!(event.getClickedInventory().getHolder(false) instanceof WandererShopMenu)) {
            return;
        }
        if (!isAllowedClick(event)) {
            return;
        }

        int slot = event.getSlot();
        if (menu.isInfoSlot(slot)) {
            return;
        }
        if (!menu.isOfferSlot(slot)) {
            return;
        }
        menu.handleOfferClick(slot);
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (event.getInventory().getHolder(false) instanceof WandererShopMenu menu) {
            shopRotationService.unregisterOpenMenu(menu);
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (event.getInventory().getHolder(false) instanceof WandererShopMenu) {
            event.setCancelled(true);
        }
    }

    private boolean isAllowedClick(InventoryClickEvent event) {
        ClickType click = event.getClick();
        if (click != ClickType.LEFT && click != ClickType.RIGHT) {
            return false;
        }
        InventoryAction action = event.getAction();
        return action == InventoryAction.PICKUP_ALL
                || action == InventoryAction.PICKUP_HALF
                || action == InventoryAction.PICKUP_ONE
                || action == InventoryAction.PICKUP_SOME
                || action == InventoryAction.NOTHING;
    }
}
