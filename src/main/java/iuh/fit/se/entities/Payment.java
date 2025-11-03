package iuh.fit.se.entities;

import iuh.fit.se.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Payment {
    @Id
    private String paymentID;
    private double amount;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    private LocalDate paymentDate;
    private String status;
    @ManyToOne
    private Booking booking;
    @OneToOne(mappedBy = "payment")
    @ToString.Exclude
    private Invoice invoice;
}
