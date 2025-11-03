package iuh.fit.se.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Invoice {
    @Id
    private String invoiceID;
    private LocalDate issuedDate;
    private double totalAmount;
    private double tax;
    @OneToOne
    @ToString.Exclude
    private Payment payment;
}
