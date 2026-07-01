package bm.b0b0b0.SoulTraveler.economy;

import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public final class PlayerPointsEconomyProvider implements EconomyProvider {

    private PlayerPointsAPI api;

    public void hook() {
        if (Bukkit.getPluginManager().getPlugin("PlayerPoints") == null) {
            api = null;
            return;
        }
        PlayerPoints plugin = PlayerPoints.getInstance();
        api = plugin == null ? null : plugin.getAPI();
    }

    @Override
    public CurrencyType currency() {
        return CurrencyType.PLAYER_POINTS;
    }

    @Override
    public boolean isAvailable() {
        return api != null;
    }

    @Override
    public boolean has(Player player, long amount) {
        if (api == null) {
            return false;
        }
        if (amount > Integer.MAX_VALUE) {
            return false;
        }
        return api.look(player.getUniqueId()) >= (int) amount;
    }

    @Override
    public boolean withdraw(Player player, long amount) {
        if (api == null) {
            return false;
        }
        if (amount > Integer.MAX_VALUE) {
            return false;
        }
        int points = (int) amount;
        if (api.look(player.getUniqueId()) < points) {
            return false;
        }
        return api.take(player.getUniqueId(), points);
    }

    @Override
    public boolean deposit(Player player, long amount) {
        if (api == null) {
            return false;
        }
        if (amount > Integer.MAX_VALUE) {
            return false;
        }
        return api.give(player.getUniqueId(), (int) amount);
    }
}
