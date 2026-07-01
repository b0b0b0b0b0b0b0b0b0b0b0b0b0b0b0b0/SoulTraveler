package bm.b0b0b0.SoulTraveler.economy;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;
import org.bukkit.entity.Player;

import java.util.EnumMap;
import java.util.Map;

public final class EconomyService {

    private final PluginConfig pluginConfig;
    private final CurrencyFormatter currencyFormatter;
    private final Map<CurrencyType, EconomyProvider> providers = new EnumMap<>(CurrencyType.class);

    public EconomyService(
            PluginConfig pluginConfig,
            CurrencyFormatter currencyFormatter,
            VaultEconomyProvider vault,
            PlayerPointsEconomyProvider playerPoints
    ) {
        this.pluginConfig = pluginConfig;
        this.currencyFormatter = currencyFormatter;
        providers.put(CurrencyType.VAULT, vault);
        providers.put(CurrencyType.PLAYER_POINTS, playerPoints);
    }

    public void hook() {
        providers.get(CurrencyType.VAULT).hook();
        providers.get(CurrencyType.PLAYER_POINTS).hook();
    }

    public CurrencyType resolveCurrency(ShopItemDefinition item) {
        CurrencyType requested = item.currency();
        if (requested == CurrencyType.AUTO) {
            requested = pluginConfig.settings().defaultCurrency;
        }
        if (requested == CurrencyType.PLAYER_POINTS && !provider(CurrencyType.PLAYER_POINTS).isAvailable()) {
            if (pluginConfig.settings().fallbackToVault) {
                return CurrencyType.VAULT;
            }
            return CurrencyType.PLAYER_POINTS;
        }
        if (requested == CurrencyType.VAULT && !provider(CurrencyType.VAULT).isAvailable()) {
            if (provider(CurrencyType.PLAYER_POINTS).isAvailable()) {
                return CurrencyType.PLAYER_POINTS;
            }
        }
        return requested;
    }

    public boolean isCurrencyOperational(CurrencyType currency) {
        return provider(currency).isAvailable();
    }

    public boolean has(Player player, CurrencyType currency, double amount) {
        return provider(currency).has(player, currencyFormatter.wholeAmount(amount));
    }

    public boolean withdraw(Player player, CurrencyType currency, double amount) {
        return provider(currency).withdraw(player, currencyFormatter.wholeAmount(amount));
    }

    public boolean deposit(Player player, CurrencyType currency, double amount) {
        return provider(currency).deposit(player, currencyFormatter.wholeAmount(amount));
    }

    public String format(CurrencyType currency, double amount) {
        return currencyFormatter.format(currency, amount);
    }

    public long wholeAmount(double amount) {
        return currencyFormatter.wholeAmount(amount);
    }

    private EconomyProvider provider(CurrencyType currency) {
        EconomyProvider economyProvider = providers.get(currency);
        if (economyProvider == null) {
            throw new IllegalArgumentException("Unknown currency: " + currency);
        }
        return economyProvider;
    }
}
