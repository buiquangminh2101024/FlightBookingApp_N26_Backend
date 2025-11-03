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
public class Ticket {
    @Id
    private String ticketID;
    @ManyToOne
    @ToString.Exclude
    private Passenger passenger;
    @ManyToOne
    @ToString.Exclude
    private FlightInstance flightInstance;
    @OneToOne
    @ToString.Exclude
    private Seat seat;
}
