package iuh.fit.se.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Airline {
    @Id
    private String airlineID;
    private String name;
    @OneToMany(mappedBy = "airline")
    @ToString.Exclude
    private Set<FlightInstance> flightInstances;
}
