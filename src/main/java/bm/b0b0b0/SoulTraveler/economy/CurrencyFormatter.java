package bm.b0b0b0.SoulTraveler.economy;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.model.CurrencyType;

public final class CurrencyFormatter {

    private final PluginConfig pluginConfig;

    public CurrencyFormatter(PluginConfig pluginConfig) {
        this.pluginConfig = pluginConfig;
    }

    public String format(CurrencyType currency, double amount) {
        long whole = wholeAmount(amount);
        String symbol = symbol(currency);
        return whole + " " + symbol;
    }

    public long wholeAmount(double amount) {
        return Math.max(0L, Math.round(amount));
    }

    private String symbol(CurrencyType currency) {
        if (currency == CurrencyType.PLAYER_POINTS) {
            return pluginConfig.settings().playerPointsCurrencySymbol;
        }
        return pluginConfig.settings().vaultCurrencySymbol;
    }
}
