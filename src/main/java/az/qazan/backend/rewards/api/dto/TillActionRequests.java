package az.qazan.backend.rewards.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/** Bodies of the cashier's actions in a till window. */
public final class TillActionRequests {

    private TillActionRequests() {
    }

    public record Stamp(@NotNull UUID programId, @Min(1) @Max(10) int count) {}

    public record Coins(@Min(1) @Max(100000) int amount) {}

    public record Buy(@NotNull UUID coinRewardId) {}
}
