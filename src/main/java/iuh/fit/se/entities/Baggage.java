package iuh.fit.se.entities;

import iuh.fit.se.enums.BaggageType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Baggage {
    @Id
    private String baggageID;
    private double weight;
    private double price;
    @Enumerated(EnumType.STRING)
    private BaggageType type;
    @ManyToOne
    private Passenger passenger;
}
