package com.example.oauth2_api.config;

import com.example.oauth2_api.dto.EndpointDto;
import com.example.oauth2_api.dto.PermissionDto;
import com.example.oauth2_api.service.PermissionService;
import com.example.oauth2_api.util.CommonUtils;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.fileupload.RequestContext;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.authorization.AuthorizationResult;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

@Component
@RequiredArgsConstructor
public class CustomAuthorizationManager
        implements AuthorizationManager<RequestAuthorizationContext> {

    private final PermissionService permissionService;

    private final AntPathMatcher matcher = new AntPathMatcher();

    private static final List<String> publicRoutes = List.of("/hello-employee",
            "/evict-role-cache",
            "/evict-permission-cache");

    @Override
    public @Nullable AuthorizationResult authorize(Supplier<? extends @Nullable Authentication> authSupplier, RequestAuthorizationContext requestAuthorizationContext) {


        JwtAuthenticationToken authentication = (JwtAuthenticationToken) authSupplier.get();

        if(authentication == null)
            throw new AuthenticationCredentialsNotFoundException("Authentication required");

        HttpServletRequest request = requestAuthorizationContext.getRequest();

        System.out.println(request.getRequestURI());
        if(publicRoutes.contains(request.getRequestURI()))
            return new AuthorizationDecision(true);

        Jwt jwt = authentication.getToken();

        List<String> roles = CommonUtils.extractRoleListFromToken(jwt);

        List<String> permissions = permissionService.getPermissionByRoleList(roles);

        List<EndpointDto> allEndpoints = permissionService.findAllEndPoints();

        for(var endpoint : allEndpoints) {
            System.out.println("endpoint method : " + endpoint.getMethod());
            System.out.println("request method : " + request.getMethod());
            if(endpoint.getMethod().equalsIgnoreCase(request.getMethod())) {
                if(matcher.match(endpoint.getPath(), request.getRequestURI())) {
                   boolean authorize = permissions.stream()
                           .anyMatch(p ->  p.equals(endpoint.getPermission()));

                   return new AuthorizationDecision(authorize);
                }
            }
        }

//        PermissionDto permissionDto = permissionService.findByURI(request.getRequestURI(), request.getMethod());
//
//        boolean hasPermission = permissions.stream()
//                .anyMatch(p -> permissionDto.getPermissionName().equals(p));

        return new AuthorizationDecision(false);
    }
}
