package iuh.fit.se.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class FlightFacility {
    @Id
    private String flightFacilityID;
    private String facilityName;
    private String description;
    private boolean isAvailable;
    @ManyToOne
    private FlightInstance flightInstance;
}
