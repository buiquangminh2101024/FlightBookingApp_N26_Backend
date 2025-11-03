package iuh.fit.se.repositories;

import iuh.fit.se.entities.Baggage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BaggageRepository extends JpaRepository<Baggage, String> {
}
