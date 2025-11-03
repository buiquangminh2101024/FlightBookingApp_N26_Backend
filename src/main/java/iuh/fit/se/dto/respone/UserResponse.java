package iuh.fit.se.dto.respone;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String userID;
    private String fullName;
    private String email;
    private String phoneNumber;
}
