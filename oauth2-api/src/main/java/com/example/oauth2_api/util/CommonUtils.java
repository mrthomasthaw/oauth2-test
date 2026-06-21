package com.example.oauth2_api.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@Component
public class CommonUtils {

    private static String KEYCLOAK_ADDRESS;

    private static String KEYCLOAK_REALM;

    private static String KEYCLOAK_CLIENT_ID;

    private static ObjectMapper OBJECT_MAPPER;

    @Value("${keycloak.server.address}")
    public void setKeycloakAddress(String address) {
        KEYCLOAK_ADDRESS = address;
    }

    @Value("${keycloak.realm}")
    public void setKeycloakRealm(String realm) {
        KEYCLOAK_REALM = realm;
    }

    @Value("${keycloak.client-id}")
    public void setKeycloakClientId(String clientId) {
        KEYCLOAK_CLIENT_ID = clientId;
    }

    public static String getUserUri() {
        return CommonUtils.KEYCLOAK_ADDRESS + "/admin/realms/" + CommonUtils.KEYCLOAK_REALM + "/users";
    }

    public static ObjectMapper getObjectMapper() {
        if(OBJECT_MAPPER == null)
            OBJECT_MAPPER = new ObjectMapper();

        return OBJECT_MAPPER;
    }

    public static HttpEntity<String> getHttpEntity(Authentication authentication) {
        HttpHeaders headers = new HttpHeaders();

        headers.setBearerAuth(getTokenValue(authentication));
        headers.setContentType(MediaType.APPLICATION_JSON);

        return new HttpEntity<>(headers);
    }

    private static String getTokenValue(Authentication authentication) {
        Jwt token = (Jwt) authentication.getPrincipal();

        if(token == null) return "";

        if(token.getTokenValue() == null) return "";

        return token.getTokenValue();
    }

    public static List<String> extractRoleListFromToken(Jwt jwt) {
        var clientRole = (Map<String, Object>) jwt.getClaims().get("resource_access");

        if(clientRole == null) return Collections.emptyList();

        var testClient = (Map<String, Object>) clientRole.get(KEYCLOAK_CLIENT_ID);

        if(testClient == null) return Collections.emptyList();

        var roles = (Collection<String>) testClient.get("roles");

        return roles.stream().toList();
    }
}
