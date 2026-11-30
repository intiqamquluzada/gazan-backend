package az.qazan.backend.rewards.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpendSessionEventRepository extends JpaRepository<SpendSessionEvent, UUID> {

    List<SpendSessionEvent> findAllBySessionIdOrderByCreatedAtAsc(UUID sessionId);
}
