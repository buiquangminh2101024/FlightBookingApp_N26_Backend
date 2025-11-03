package iuh.fit.se.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Passenger {
    @Id
    private String passengerID;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String passportNumber;
    private String nationality;
    @ManyToOne
    private Booking booking;
    @OneToMany(mappedBy = "passenger")
    @ToString.Exclude
    private Set<Baggage> baggages;
    @OneToMany(mappedBy = "passenger")
    @ToString.Exclude
    private Set<Ticket> tickets;
}
