package edu.kh.istad.Ecomerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(

        @NotBlank
        @Size(min=5 ,max=24)
        String username,

        @NotBlank
        @Email
        @Size(max = 60)
        String email,

        @NotBlank
        @Size(max = 11)
        String phoneNumber,


        @NotBlank
        @Size(min=12 ,max=20)
        String password,

        @NotBlank
        @Size(min=5, max=50)
        String fullname


) {
}
