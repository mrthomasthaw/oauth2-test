package com.example.oauth2_api.config;

import com.example.oauth2_api.dto.ApiResponse;
import com.example.oauth2_api.util.CommonUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {

        response.setContentType("application/json");
        CommonUtils.getObjectMapper().writeValue(
                response.getWriter(),
                ApiResponse.error(HttpStatus.UNAUTHORIZED.value(), "Authentication Failed"));
    }
}
