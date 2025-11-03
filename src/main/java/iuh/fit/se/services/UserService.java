package iuh.fit.se.services;

import iuh.fit.se.dto.request.UserCreateRequest;
import iuh.fit.se.dto.request.UserUpdateRequest;
import iuh.fit.se.dto.respone.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    List<UserResponse> findAll();
    UserResponse findById(String id);
    UserResponse updateUser(String id, UserUpdateRequest request);
    void deleteUser(String id);
    boolean checkOwned(String id);
}
