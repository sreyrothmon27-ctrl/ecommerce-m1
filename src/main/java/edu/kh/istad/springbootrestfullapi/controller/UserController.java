package edu.kh.istad.springbootrestfullapi.controller;

import edu.kh.istad.springbootrestfullapi.dto.UserCreateRequest;
import edu.kh.istad.springbootrestfullapi.dto.UserResponse;
import edu.kh.istad.springbootrestfullapi.dto.UserUpdateRequest;
import edu.kh.istad.springbootrestfullapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping ("/api/v1/users")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;

    @PatchMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest){
        return userService.updateById(id,userUpdateRequest);
    }

   @ResponseStatus(HttpStatus.NO_CONTENT)

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }


   @ResponseStatus(HttpStatus.CREATED)

    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
       return userService.create(userCreateRequest);
    }


    @GetMapping
    public List<UserResponse>getAll() {
        return userService.getAll();

    }
    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id){
       return userService.getById(id);
    }


}
