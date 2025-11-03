package iuh.fit.se.entities;

import jakarta.persistence.*;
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
public class Booking {
    @Id
    private String bookingID;
    private LocalDate bookingDate;
    private String status;
    private double totalAmount;
    private int numAdults;
    private int numChildren;
    private int numInfants;
    @ManyToOne
    private User user;
    @OneToMany(mappedBy = "booking", fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Payment> payments;
    @OneToMany(mappedBy = "booking")
    @ToString.Exclude
    private Set<Passenger> passenger;
    @OneToMany(mappedBy = "booking")
    @ToString.Exclude
    private Set<FlightInstance> flightInstances;
}
