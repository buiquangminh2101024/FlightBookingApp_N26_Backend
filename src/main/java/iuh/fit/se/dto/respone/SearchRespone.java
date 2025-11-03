package iuh.fit.se.dto.respone;

import lombok.*;

import java.time.LocalTime;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchRespone {
    private Set<FlightRespone> flightRespones;

    @Getter @Setter
    @EqualsAndHashCode
    static class FlightRespone {
        @EqualsAndHashCode.Include
        private String from;
        @EqualsAndHashCode.Include
        private String to;
        private LocalTime departureTime;
        private LocalTime arrivalTime;
    }
}
