package bm.b0b0b0.SoulTraveler.model;

public record OfferSlotState(
        String itemId,
        int discountPercent,
        long finalPrice,
        CurrencyType resolvedCurrency,
        boolean revealed,
        boolean purchased,
        boolean purchasing
) {
    public OfferSlotState(String itemId, int discountPercent, long finalPrice, CurrencyType resolvedCurrency, boolean revealed) {
        this(itemId, discountPercent, finalPrice, resolvedCurrency, revealed, false, false);
    }

    public OfferSlotState withPurchasing() {
        return new OfferSlotState(itemId, discountPercent, finalPrice, resolvedCurrency, revealed, purchased, true);
    }

    public OfferSlotState withoutPurchasing() {
        return new OfferSlotState(itemId, discountPercent, finalPrice, resolvedCurrency, revealed, purchased, false);
    }

    public OfferSlotState asPurchased() {
        return new OfferSlotState(itemId, discountPercent, finalPrice, resolvedCurrency, revealed, true, false);
    }
}
