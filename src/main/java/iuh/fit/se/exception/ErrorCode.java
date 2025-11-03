package iuh.fit.se.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized Exception", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(1001, "Invalid message key", HttpStatus.INTERNAL_SERVER_ERROR), //Cho trường hợp đưa vào message không có trong enum
    USER_EXIST(1002, "Đã tồn tại người dùng", HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND(1003, "Không tìm thấy người dùng", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1004, "Xác thực thất bại", HttpStatus.BAD_REQUEST),
    UNOWNED(1005, "Unowned", HttpStatus.FORBIDDEN),
    REGISTRATION_FAILED(1006, "Registration failed", HttpStatus.BAD_REQUEST),
    AUTHENTICATED_EMAIL_FAIL(1007, "Xác thực email thất bại", HttpStatus.BAD_REQUEST),
    ;

    private int code;
    private String message;
    private HttpStatus httpStatus;
}
