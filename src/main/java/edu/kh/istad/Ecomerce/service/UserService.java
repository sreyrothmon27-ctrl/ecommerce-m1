package edu.kh.istad.Ecomerce.service;

import edu.kh.istad.Ecomerce.dto.UserCreateRequest;
import edu.kh.istad.Ecomerce.dto.UserResponse;
import edu.kh.istad.Ecomerce.dto.UserUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {
    // Delete user by id
    // return type
    // parameter type





public void deleteById(UUID id);


    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse>getAll();

    UserResponse getById(UUID id);

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);
}
