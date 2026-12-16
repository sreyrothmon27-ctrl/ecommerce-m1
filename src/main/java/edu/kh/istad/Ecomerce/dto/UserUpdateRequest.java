package edu.kh.istad.Ecomerce.dto;

public record UserUpdateRequest(
        String fullname,
        Boolean isActive
) {
}
