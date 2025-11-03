package iuh.fit.se.entities;

import iuh.fit.se.enums.CabinClassType;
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
public class CabinClass {
    @Id
    private String classID;
    private String name;
    @Enumerated(EnumType.STRING)
    private CabinClassType type;
    private double multiplier;
    @OneToMany(mappedBy = "cabinClass", fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Seat> seats;
}
