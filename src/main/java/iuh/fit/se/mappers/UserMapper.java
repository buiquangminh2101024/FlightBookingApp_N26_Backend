package iuh.fit.se.mappers;

import iuh.fit.se.dto.request.UserCreateRequest;
import iuh.fit.se.dto.request.UserUpdateRequest;
import iuh.fit.se.dto.respone.UserResponse;
import iuh.fit.se.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest request);
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
    UserResponse toUserResponse(User user);
}
