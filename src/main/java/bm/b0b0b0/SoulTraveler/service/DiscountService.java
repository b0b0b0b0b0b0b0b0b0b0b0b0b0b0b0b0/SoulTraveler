package bm.b0b0b0.SoulTraveler.service;

import bm.b0b0b0.SoulTraveler.model.DiscountTier;
import bm.b0b0b0.SoulTraveler.model.ShopItemDefinition;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class DiscountService {

    public int rollPercent(ShopItemDefinition item) {
        List<DiscountTier> tiers = item.discountTiers();
        if (tiers.isEmpty()) {
            return 10;
        }

        int totalWeight = 0;
        for (DiscountTier tier : tiers) {
            totalWeight += Math.max(0, tier.weight);
        }
        if (totalWeight <= 0) {
            DiscountTier first = tiers.getFirst();
            return Math.max(0, first.percent);
        }

        int roll = ThreadLocalRandom.current().nextInt(totalWeight);
        int cursor = 0;
        for (DiscountTier tier : tiers) {
            int weight = Math.max(0, tier.weight);
            cursor += weight;
            if (roll < cursor) {
                return Math.max(0, tier.percent);
            }
        }
        return Math.max(0, tiers.getLast().percent);
    }

    public long discountedPrice(double basePrice, int discountPercent) {
        double clamped = Math.min(100, Math.max(0, discountPercent));
        double raw = basePrice * (1.0 - clamped / 100.0);
        return Math.max(0L, Math.round(raw));
    }
}
