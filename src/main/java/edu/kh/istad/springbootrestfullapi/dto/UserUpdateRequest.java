package edu.kh.istad.springbootrestfullapi.dto;

public record UserUpdateRequest(
        String fullname,
        Boolean isActive
) {
}
