package iuh.fit.se.repositories;

import iuh.fit.se.entities.FlightInstance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightInstanceRepository extends JpaRepository<FlightInstance, String> {
}
