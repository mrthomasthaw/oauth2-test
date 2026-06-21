package com.example.oauth2_api.dto;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public record ApiResponse<T>(
        int statusCode,
        T data,
        String message
) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<T>(HttpStatus.OK.value(), data, "Success");
    }

    public static <T> ApiResponse<T> error(int statusCode, String message) {
        return new ApiResponse<T>(statusCode, null, message);
    }
}
