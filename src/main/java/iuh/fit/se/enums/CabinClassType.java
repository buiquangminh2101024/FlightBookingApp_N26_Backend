package iuh.fit.se.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CabinClassType {
    Economy("Economy"),
    Business("Business"),
    Premium_Economy("Premium Economy"),
    First("First"),;

    @JsonValue
    private String typeName;
}
