package com.example.oauth2_admin.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.stereotype.Component;

@Component
public class CommonUtil {


    private static String KEY_CLOAK_ADDRESS;

    private static String REST_API_ADDRESS;

    private static String KEYCLOAK_REALM;

    private static String KEYCLOAK_CLIENT_ID;

    private static String ROLE_CLIENT_UID;

    private static String ROLE_CLIENT_NAME;


    @Value("${keycloak.server.address}")
    public void setKEY_CLOAK_ADDRESS(String keycloakServerAddress) {
        KEY_CLOAK_ADDRESS = keycloakServerAddress;
    }

    @Value("${rest-api.server.address}")
    public void setRestApiAddress(String restApiAddress) {
        REST_API_ADDRESS = restApiAddress;
    }

    @Value("${keycloak.realm}")
    public void setKeycloakRealm(String realm) {
        KEYCLOAK_REALM = realm;
    }

    @Value("${keycloak.role-client-uid}")
    public void setKeycloakRoleClientUid(String roleClientUid) {
        ROLE_CLIENT_UID = roleClientUid;
    }

    @Value("${keycloak.role-client-name}")
    public void setKeycloakRoleClientName(String roleClientName) {
        ROLE_CLIENT_NAME = roleClientName;
    }

    @Value("${keycloak.client-id}")
    public void setKeycloakClientId(String clientId) {
        KEYCLOAK_CLIENT_ID = clientId;
    }

    public static String getKeyCloakClient() {
        return KEYCLOAK_CLIENT_ID;
    }

    public static String getKeyCloakAddress() {
        return KEY_CLOAK_ADDRESS;
    }

    public static String getRestApiAddress() {
        return REST_API_ADDRESS;
    }

    public static String getRoleClientUri() {
        return CommonUtil.getKeyCloakAddress() + "/admin/realms/" + CommonUtil.KEYCLOAK_REALM +"/clients/" + CommonUtil.ROLE_CLIENT_UID + "/roles";
    }

    public static HttpEntity<String> getHttpEntity(OAuth2AuthorizedClient authorizedClient) {
        HttpHeaders headers = new HttpHeaders();

        headers.setBearerAuth(getTokenValue(authorizedClient));
        headers.setContentType(MediaType.APPLICATION_JSON);

        return new HttpEntity<>(headers);
    }

    private static String getTokenValue(OAuth2AuthorizedClient authorizedClient) {
        var token = authorizedClient.getAccessToken();

        if(token == null) return "";

        if(token.getTokenValue() == null) return "";

        return token.getTokenValue();
    }
}
