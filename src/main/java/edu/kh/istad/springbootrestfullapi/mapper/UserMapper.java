package edu.kh.istad.springbootrestfullapi.mapper;

import edu.kh.istad.springbootrestfullapi.dto.UserCreateRequest;
import edu.kh.istad.springbootrestfullapi.dto.UserResponse;
import edu.kh.istad.springbootrestfullapi.dto.UserUpdateRequest;
import edu.kh.istad.springbootrestfullapi.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // weite mapping logic
    // Source type=User entity
    // target type=UserResposne dto as return type

UserResponse mapUserToUserResposne(User user);
User mapUserCreateRequestToUser (UserCreateRequest userCreateRequest);

@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserToUpdateRequest(UserUpdateRequest userUpdateRequest, @MappingTarget User user);

}


