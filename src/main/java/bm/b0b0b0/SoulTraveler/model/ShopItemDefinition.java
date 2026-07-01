package bm.b0b0b0.SoulTraveler.model;

import java.util.List;

public record ShopItemDefinition(
        String id,
        String material,
        int amount,
        double basePrice,
        CurrencyType currency,
        List<DiscountTier> discountTiers
) {
}
