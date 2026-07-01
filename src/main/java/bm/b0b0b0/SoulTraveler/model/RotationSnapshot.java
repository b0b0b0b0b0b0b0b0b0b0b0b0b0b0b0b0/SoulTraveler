package bm.b0b0b0.SoulTraveler.model;

import java.util.List;

public record RotationSnapshot(
        List<String> offerItemIds,
        long nextRotationAtMillis
) {
}
