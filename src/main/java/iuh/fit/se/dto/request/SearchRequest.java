package iuh.fit.se.dto.request;

import iuh.fit.se.enums.CabinClassType;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class SearchRequest {
    private Set<FlightRequest> flightRequests;
    private int numAdults;
    private int numChildren;
    private int numInfants;
    private CabinClassType cabinClassType;

    @Getter @Setter
    @EqualsAndHashCode
    static class FlightRequest {
        @EqualsAndHashCode.Include
        private String from;
        @EqualsAndHashCode.Include
        private String to;
        private LocalDate departureDate;
        private LocalDate arrivalDate;
    }
}
