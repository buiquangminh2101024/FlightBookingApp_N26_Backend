package iuh.fit.se.repositories;

import iuh.fit.se.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepositoy extends JpaRepository<Booking, String> {
}
