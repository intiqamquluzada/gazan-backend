package az.qazan.backend.rewards.domain;

import az.qazan.backend.common.audit.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/** One thing the cashier did in a customer's till window. */
@Entity
@Table(name = "spend_session_events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpendSessionEvent extends BaseEntity {

    public static final String STAMP = "STAMP";
    public static final String COINS = "COINS";
    public static final String USE = "USE";
    public static final String BUY = "BUY";

    @Column(name = "session_id", nullable = false)
    private UUID sessionId;

    @Column(name = "kind", nullable = false, length = 16)
    private String kind;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "amount", nullable = false)
    private int amount;

    @Column(name = "staff_id")
    private UUID staffId;
}
