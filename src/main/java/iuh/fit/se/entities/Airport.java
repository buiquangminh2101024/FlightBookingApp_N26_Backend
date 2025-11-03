package iuh.fit.se.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Airport {
    @Id
    private String airportID;
    private String name;
    private String airportCode;
    private String cityName;
    private String country;
    @OneToMany(mappedBy = "departureAirport")
    @ToString.Exclude
    private Set<FlightInstance> departingFlightInstances;
    @OneToMany(mappedBy = "arrivalAirport")
    @ToString.Exclude
    private Set<FlightInstance> arrivingFlightInstances;
}
