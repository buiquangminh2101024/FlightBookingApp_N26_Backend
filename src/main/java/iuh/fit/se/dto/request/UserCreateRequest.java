package iuh.fit.se.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequest {
    private String userID;
    private String fullName;
    @Email(message = "Sai định dạng email")
    private String email;
    private String password;
    @Pattern(regexp = "^\\d{10}$", message = "Điện thoại phải có 10 chữ số")
    private String phoneNumber;
}
