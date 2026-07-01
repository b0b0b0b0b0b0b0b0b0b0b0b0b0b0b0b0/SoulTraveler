package bm.b0b0b0.SoulTraveler.listener;

import bm.b0b0b0.SoulTraveler.service.ShopRotationService;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public final class RotationTicker extends BukkitRunnable {

    private final ShopRotationService shopRotationService;

    public RotationTicker(ShopRotationService shopRotationService) {
        this.shopRotationService = shopRotationService;
    }

    public void start(JavaPlugin plugin) {
        runTaskTimer(plugin, 20L, 20L);
    }

    @Override
    public void run() {
        shopRotationService.tick();
    }
}
