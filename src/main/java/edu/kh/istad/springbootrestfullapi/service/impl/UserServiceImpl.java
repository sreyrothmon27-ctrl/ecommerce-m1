package edu.kh.istad.springbootrestfullapi.service.impl;

import edu.kh.istad.springbootrestfullapi.dto.UserCreateRequest;
import edu.kh.istad.springbootrestfullapi.dto.UserResponse;
import edu.kh.istad.springbootrestfullapi.dto.UserUpdateRequest;
import edu.kh.istad.springbootrestfullapi.mapper.UserMapper;
import edu.kh.istad.springbootrestfullapi.model.User;
import edu.kh.istad.springbootrestfullapi.repository.UserRepository;
import edu.kh.istad.springbootrestfullapi.service.UserService;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.mapstruct.Mapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
@Slf4j


public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;



    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

         log.info("Before Mapping user: {}",user);
         userMapper.mapUserToUpdateRequest(userUpdateRequest,user);
         log.info("After Mapping:{}",user);

         userRepository.save(user);

         return userMapper.mapUserToUserResposne(user);
    }




    @Override
    public void deleteById(UUID id) {
        User user=userRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {



        // validate username
//        if (userRepository.existsByUsernameIsAndIsActive(userCreateRequest.username())){
//            throw new ResponseStatusException(HttpStatus.CONFLICT,
//                    "Username already exists");
//        }

        userRepository.findAllByUsernameAndIsActiveTrue(userCreateRequest.username())
                .ifPresent(user -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT,
                            "Username already exists");
                });


        User user= userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {} ",user.getId());


        return userMapper.mapUserToUserResposne(savedUser);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResposne)
                .toList() ;

    }

    @Override
    public UserResponse getById(UUID id){
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResposne)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }}

