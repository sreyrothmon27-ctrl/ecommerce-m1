package edu.kh.istad.Ecomerce.service.impl;

import edu.kh.istad.Ecomerce.dto.UserCreateRequest;
import edu.kh.istad.Ecomerce.dto.UserResponse;
import edu.kh.istad.Ecomerce.dto.UserUpdateRequest;
import edu.kh.istad.Ecomerce.mapper.UserMapper;
import edu.kh.istad.Ecomerce.model.Customer;
import edu.kh.istad.Ecomerce.model.User;
import edu.kh.istad.Ecomerce.repository.CustomerRepository;
import edu.kh.istad.Ecomerce.repository.UserRepository;
import edu.kh.istad.Ecomerce.service.UserService;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j


public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final UserMapper userMapper;


    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        log.info("Before mapping: {}", user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping: {}", user);

        userRepository.save(user);

        return userMapper.mapUserToUserResponse(user);
    }


    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        userRepository.delete(user);
    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        validateUsername(userCreateRequest.username());
        validateEmail(userCreateRequest.email());
        validatePhoneNumber(userCreateRequest.phoneNumber());

        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId()); // @Slf4j

        // Auto create customer for this user
        Customer customer = new Customer();
        customer.setUser(savedUser);
        customer.setEmail(userCreateRequest.email());
        customer.setPhoneNumber(userCreateRequest.phoneNumber());
        customer.setIsDeleted(false);

        customerRepository.save(customer);

        return userMapper.mapUserToUserResponse(savedUser);
    }


    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }


    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }

    // ----- write private logic here
    private void validateUsername(String username) {
        // Validate username
        //        if (userRepository.existsByUsername(userCreateRequest.username())) {
        //            throw new ResponseStatusException(
        //                    HttpStatus.CONFLICT,
        //                    "Username already exists"
        //            );
        //        }

        userRepository.findByUsernameAndIsActiveTrue(username)
                .ifPresent((user) -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Username already exists"
                    );
                });
    }

    private void validateEmail(String email) {
        if (customerRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (customerRepository.existsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already exists"
            );
        }
    }

}