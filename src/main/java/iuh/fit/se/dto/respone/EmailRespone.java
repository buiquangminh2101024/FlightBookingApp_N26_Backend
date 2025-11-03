package iuh.fit.se.dto.respone;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailRespone {
    private String key;
    private Date expiredAt;
}
