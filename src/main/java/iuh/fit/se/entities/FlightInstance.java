package iuh.fit.se.entities;

import iuh.fit.se.enums.FlightSegmentType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class FlightInstance {
    @Id
    private String flightInstanceID;
    private String flightNumber;
    private LocalDateTime departureTime;
    @ManyToOne
    @JoinColumn
    private Airport departureAirport;
    private LocalDateTime arrivalTime;
    @ManyToOne
    @JoinColumn
    private Airport arrivalAirport;
    private double price;
    @Enumerated(EnumType.STRING)
    private FlightSegmentType flightSegmentType;
    @ManyToOne
    private Booking booking;
    @OneToMany(mappedBy = "flightInstance")
    @ToString.Exclude
    private Set<FlightFacility> flightFacilities;
    @ManyToOne
    private Airline airline;
    @OneToMany(mappedBy = "flightInstance")
    @ToString.Exclude
    private Set<Seat> seats;
    @OneToMany(mappedBy = "flightInstance")
    @ToString.Exclude
    private Set<Ticket> tickets;
}
