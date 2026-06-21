package com.example.oauth2_api.controller_advice;

import com.example.oauth2_api.dto.ApiResponse;
import com.example.oauth2_api.exception.ExternalApiCallException;
import com.example.oauth2_api.util.CommonUtils;
import jakarta.persistence.EntityExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Map;

@RestControllerAdvice
public class GlobalControllerAdvice {


    @ExceptionHandler(EntityExistsException.class)
    public ApiResponse<Void> handleException(EntityExistsException e) {
        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage());
    }

    @ExceptionHandler(ExternalApiCallException.class)
    public ApiResponse<Void> handleException(ExternalApiCallException e) {
        return ApiResponse.error(e.getStatusCode().value(), e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Void> handleException(Exception e) {
        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Something went wrong");
    }
}
