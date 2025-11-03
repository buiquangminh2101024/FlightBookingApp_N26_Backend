package iuh.fit.se.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class EmailRequest {
    private String key;
    private UserCreateRequest userCreateRequest;
    private Date expiredAt;
}
