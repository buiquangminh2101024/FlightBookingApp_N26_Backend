package iuh.fit.se.services;

import iuh.fit.se.dto.request.EmailRequest;
import iuh.fit.se.dto.request.UserCreateRequest;
import iuh.fit.se.dto.respone.EmailRespone;
import iuh.fit.se.dto.respone.UserResponse;

public interface EmailService {
    EmailRespone authenticateEmail(UserCreateRequest request);
    UserResponse createUser(EmailRequest request);
}
