package iuh.fit.se.repositories;

import iuh.fit.se.entities.FlightFacility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightFacilityRepository extends JpaRepository<FlightFacility, String> {
}
