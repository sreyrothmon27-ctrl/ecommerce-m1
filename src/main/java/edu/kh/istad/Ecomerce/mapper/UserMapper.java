package edu.kh.istad.Ecomerce.mapper;

import edu.kh.istad.Ecomerce.dto.UserCreateRequest;
import edu.kh.istad.Ecomerce.dto.UserResponse;
import edu.kh.istad.Ecomerce.dto.UserUpdateRequest;
import edu.kh.istad.Ecomerce.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // weite mapping logic
    // Source type=User entity
    // target type=UserResposne dto as return type
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    User mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );
}