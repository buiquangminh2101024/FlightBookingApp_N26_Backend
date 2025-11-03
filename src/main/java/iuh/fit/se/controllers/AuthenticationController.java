package iuh.fit.se.controllers;

import com.nimbusds.jose.JOSEException;
import iuh.fit.se.dto.ApiResponse;
import iuh.fit.se.dto.request.AuthenticationRequest;
import iuh.fit.se.dto.request.EmailRequest;
import iuh.fit.se.dto.request.IntrospectRequest;
import iuh.fit.se.dto.respone.AuthenticationRespone;
import iuh.fit.se.dto.respone.IntrospectRespone;
import iuh.fit.se.dto.respone.UserResponse;
import iuh.fit.se.exception.AppException;
import iuh.fit.se.exception.ErrorCode;
import iuh.fit.se.services.AuthenticationService;
import iuh.fit.se.services.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class AuthenticationController {
    private AuthenticationService authenticationService;
    private EmailService emailService;

    @PostMapping("/login")
    public ApiResponse<AuthenticationRespone> authenticate(@RequestBody AuthenticationRequest request) {
        return ApiResponse.<AuthenticationRespone>builder()
                .result(authenticationService.authenticate(request)).build();
    }

    @PostMapping("/introspect")
    public ApiResponse<IntrospectRespone> authenticate(@RequestBody IntrospectRequest request) throws ParseException, JOSEException {
        return ApiResponse.<IntrospectRespone>builder()
                .result(authenticationService.introspect(request)).build();
    }

    @PostMapping("/email/{id}")
    public ApiResponse<UserResponse> authenticateUser(@RequestBody EmailRequest request, @PathVariable String id) {
        if (id.equals(request.getUserCreateRequest().getUserID()))
            return ApiResponse.<UserResponse>builder()
                .result(emailService.createUser(request)).build();
        throw new AppException(ErrorCode.UNOWNED);
    }
}
