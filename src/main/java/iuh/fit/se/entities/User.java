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
public class User {
    @Id
    private String userID;
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Booking> bookings;
//    @Column(name = "role")
//    @ElementCollection(fetch = FetchType.LAZY)
//    @JoinTable(joinColumns = @JoinColumn(name = "user_id"))
//    private Set<String> roles;
}
