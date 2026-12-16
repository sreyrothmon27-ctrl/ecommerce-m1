package edu.kh.istad.Ecomerce.dto;

import lombok.Builder;

@Builder
public record CategoryResposne(
        Integer id,
        String name,
        String icon
) {
}