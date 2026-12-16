package edu.kh.istad.Ecomerce.exception;

import lombok.Builder;

@Builder
public record ApiErrorRespone<T>(
        String message,
        String code,
        T data

) {
}
