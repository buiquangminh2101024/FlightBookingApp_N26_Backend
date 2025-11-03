package iuh.fit.se.services.impl;

import iuh.fit.se.dto.request.EmailRequest;
import iuh.fit.se.dto.request.UserCreateRequest;
import iuh.fit.se.dto.respone.EmailRespone;
import iuh.fit.se.dto.respone.UserResponse;
import iuh.fit.se.exception.AppException;
import iuh.fit.se.exception.ErrorCode;
import iuh.fit.se.services.EmailService;
import iuh.fit.se.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
@FieldDefaults(makeFinal = true)
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
    private UserService userService;
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.duration}")
    @NonFinal
    private int duration;

    @Override
    public EmailRespone authenticateEmail(UserCreateRequest request) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        String key = passwordEncoder.encode(
                request.getUserID() + request.getPassword() + request.getEmail());
        Date expiredAt = Date.from(Instant.now().plus(Duration.ofMinutes(duration)));

        sendEmail(request, key);

        return EmailRespone.builder().expiredAt(expiredAt).key(key).build();
    }

    private void sendEmail(UserCreateRequest request, String key) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("FlightBookingApp");
        message.setTo(request.getEmail());
        message.setSubject("Xác nhận đăng ký");
        message.setText(key);

        javaMailSender.send(message);
    }

    @Override
    public UserResponse createUser(EmailRequest request) {
        String keyExpected = request.getKey();
        UserCreateRequest userCreateRequest = request.getUserCreateRequest();
        String userID = userCreateRequest.getUserID();
        String email = userCreateRequest.getEmail();
        String password = userCreateRequest.getPassword();
        Date expiredAt = request.getExpiredAt();

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        boolean match = passwordEncoder.matches(userID + password + email, keyExpected);

        if (match && expiredAt.after(Date.from(Instant.now())))
            return userService.createUser(userCreateRequest);
        throw new AppException(ErrorCode.AUTHENTICATED_EMAIL_FAIL);
    }
}
