package iuh.fit.se.controllers;

import iuh.fit.se.dto.ApiResponse;
import iuh.fit.se.dto.request.UserCreateRequest;
import iuh.fit.se.dto.request.UserUpdateRequest;
import iuh.fit.se.dto.respone.EmailRespone;
import iuh.fit.se.dto.respone.UserResponse;
import iuh.fit.se.services.EmailService;
import iuh.fit.se.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final EmailService emailService;

    public UserController(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }

    @PostMapping
    public ApiResponse<EmailRespone> createUser(@RequestBody @Valid UserCreateRequest request) {
        return ApiResponse.<EmailRespone>builder()
                .result(emailService.authenticateEmail(request)).build();
    }

    @GetMapping
    public ApiResponse<List<UserResponse>> getUsers() {
        return ApiResponse.<List<UserResponse>>builder()
                .result(userService.findAll()).build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("#id == authentication.name")
    public ApiResponse<UserResponse> getUser(@PathVariable("id") String id, HttpServletRequest request) {
        return ApiResponse.<UserResponse>builder()
                .result(userService.findById(id)).build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("#id == authentication.name")
    public ApiResponse<UserResponse> updateUser(@PathVariable("id") String id, @RequestBody UserUpdateRequest requestBody, HttpServletRequest request) {
        return ApiResponse.<UserResponse>builder()
                .result(userService.updateUser(id, requestBody)).build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteUser(@PathVariable("id") String id) {
        userService.deleteUser(id);
        return ApiResponse.<String>builder()
                .message("Đã xóa thành công").build();
    }
}
