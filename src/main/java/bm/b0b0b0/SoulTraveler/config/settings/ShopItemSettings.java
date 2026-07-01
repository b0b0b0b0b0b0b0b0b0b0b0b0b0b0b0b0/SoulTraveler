package bm.b0b0b0.SoulTraveler.config.settings;

import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import bm.b0b0b0.SoulTraveler.model.DiscountTier;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;
import net.elytrium.serializer.annotations.Comment;
import net.elytrium.serializer.annotations.CommentValue;

import java.util.ArrayList;
import java.util.List;

public class ShopItemSettings {

    @Comment({@CommentValue("Bukkit Material")})
    public String material = "DIAMOND";

    @Comment({@CommentValue("Количество в выдаче")})
    public int amount = 1;

    @Comment({@CommentValue("Базовая цена до скидки")})
    public double basePrice = 10000.0;

    @Comment({@CommentValue("VAULT | PLAYER_POINTS | AUTO (глобальная валюта из config)")})
    public CurrencyType currency = CurrencyType.AUTO;

    @Comment({@CommentValue("Весовые грани скидок: percent + weight")})
    public List<DiscountTier> discountTiers = defaultTiers();

    public ShopItemDefinition toDefinition(String id) {
        return new ShopItemDefinition(
                id,
                material,
                amount,
                basePrice,
                currency,
                discountTiers == null ? List.of() : List.copyOf(discountTiers)
        );
    }

    private static List<DiscountTier> defaultTiers() {
        List<DiscountTier> tiers = new ArrayList<>();
        tiers.add(tier(5, 40));
        tiers.add(tier(10, 30));
        tiers.add(tier(20, 20));
        tiers.add(tier(35, 8));
        tiers.add(tier(50, 2));
        return tiers;
    }

    private static DiscountTier tier(int percent, int weight) {
        DiscountTier tier = new DiscountTier();
        tier.percent = percent;
        tier.weight = weight;
        return tier;
    }
}
