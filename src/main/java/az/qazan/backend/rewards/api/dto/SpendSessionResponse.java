package az.qazan.backend.rewards.api.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * One customer's window on the till: everything the cashier can do for
 * them in this visit (stamp a campaign, add coins, hand over a gift, sell a
 * catalog item for coins) and what has been done so far.
 */
public record SpendSessionResponse(
        UUID id,
        UUID customerId,
        String customerName,
        String customerPhone,
        String avatarUrl,
        Instant createdAt,
        Instant expiresAt,
        long coinBalance,
        List<Card> cards,
        List<Reward> rewards,
        List<Program> programs,
        List<CatalogItem> catalog,
        List<Event> events
) {
    public record Card(String programTitle, int stamps, int stampsRequired, int rewardsAvailable) {}

    public record Reward(String kind, UUID id, String title, int coinCost,
                         String rewardType, java.math.BigDecimal rewardValue,
                         String rewardItem, String currency) {}

    /** A stamp campaign of the venue, with this customer's progress (0 if none yet). */
    public record Program(UUID id, String title, int stamps, int stampsRequired,
                          int rewardsAvailable, String rewardTitle) {}

    /** Something the customer can take for coins right now at the till. */
    public record CatalogItem(UUID id, String title, int coinCost) {}

    /** What happened in this visit: STAMP | COINS | USE | BUY. */
    public record Event(String kind, String title, int amount, Instant at) {}
}
