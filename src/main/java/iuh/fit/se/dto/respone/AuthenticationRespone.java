package iuh.fit.se.dto.respone;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationRespone {
    private String token;
    private boolean authenticated;
}
