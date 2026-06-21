package com.example.oauth2_api.config;

import com.example.oauth2_api.dto.ApiResponse;
import com.example.oauth2_api.util.CommonUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException)
            throws IOException, ServletException {

        CommonUtils.getObjectMapper().writeValue(
                response.getWriter(),
                ApiResponse.error(response.getStatus(), "Access Denied"));

    }
}
