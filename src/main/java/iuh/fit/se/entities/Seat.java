package iuh.fit.se.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Seat {
    @Id
    private String seatID;
    private String seatNumber;
    private double price;
    private boolean isAvailable;
    @ManyToOne
    private FlightInstance flightInstance;
    @ManyToOne
    private CabinClass cabinClass;
    @OneToOne(mappedBy = "seat")
    @ToString.Exclude
    private Ticket ticket;
}
