package io.github.idempotency.ride.booking;

import java.time.Instant;
import java.util.UUID;

public record Ride(
        long id,
        long userId,
        UUID idempotencyKey,
        Coordinates origin,
        Coordinates target,
        long amount,
        String currency,
        String stripeChargeId,
        Instant chargedAt,
        Instant createdAt,
        Instant cancelledAt
) {
    public boolean isCharged() {
        return stripeChargeId != null;
    }

    public boolean isCancelled() {
        return cancelledAt != null;
    }
}
