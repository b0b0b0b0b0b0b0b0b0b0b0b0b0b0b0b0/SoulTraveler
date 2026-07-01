package bm.b0b0b0.SoulTraveler.economy;

import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import org.bukkit.entity.Player;

public interface EconomyProvider {

    CurrencyType currency();

    boolean isAvailable();

    boolean has(Player player, long amount);

    boolean withdraw(Player player, long amount);

    boolean deposit(Player player, long amount);

    void hook();
}
