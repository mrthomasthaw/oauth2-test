package com.example.oauth2_admin.config;

import com.example.oauth2_admin.util.CommonUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.oidc.web.logout.OidcClientInitiatedLogoutSuccessHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@EnableMethodSecurity
@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain configure(HttpSecurity http, ClientRegistrationRepository clientRegistrationRepository) throws Exception {
        return http
                .authorizeHttpRequests(auth ->
                        auth
                        .requestMatchers("/", "/actuator" ,"/actuator/**")
                        .permitAll()
                        .anyRequest()
                        .authenticated())
                .oauth2Login(oauth2 -> oauth2.userInfoEndpoint(
                        userInfo -> userInfo.oidcUserService(oidcUserService())))
                .logout(logout -> logout
                        .logoutSuccessHandler(oidcLogoutSuccessHandler(clientRegistrationRepository))
                )
                .build();
    }



    @Bean
    public OidcClientInitiatedLogoutSuccessHandler oidcLogoutSuccessHandler(
            ClientRegistrationRepository clientRegistrationRepository) {

        OidcClientInitiatedLogoutSuccessHandler successHandler =
                new OidcClientInitiatedLogoutSuccessHandler(
                        clientRegistrationRepository);

        successHandler.setPostLogoutRedirectUri("http://localhost:8080");

        return successHandler;
    }

//    @Bean
//    public JwtAuthenticationConverter jwtAuthConverter() {
//        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
//        jwtConverter.setJwtGrantedAuthoritiesConverter(jwt -> {
//            var clientAccess = (Map<String, Object>) jwt.getClaims().get("resource_access");
//
//            if(clientAccess == null) return Collections.emptyList();
//
//            var clientRole = (Map<String, Object>) clientAccess.get("test-client2");
//
//            if(clientRole == null) return Collections.emptyList();
//
//            var roles = (Collection<String>) clientRole.get("roles");
//
//            if(roles == null) return Collections.emptyList();
//
//            return roles.stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                    .collect(Collectors.toList());
//
//        });
//
//        System.out.println("Hello Fuck You");
//        return jwtConverter;
//    }

//    @Bean
//    public OAuth2UserService<OAuth2UserRequest, OAuth2User> oauth2UserService() {
//
//        DefaultOAuth2UserService delegate = new DefaultOAuth2UserService();
//
//        return userRequest -> {
//
//            OAuth2User oAuth2User = delegate.loadUser(userRequest);
//
//            Map<String, Object> attributes = oAuth2User.getAttributes();
//
//            // Keycloak roles are inside "resource_access"
//            Map<String, Object> resourceAccess =
//                    (Map<String, Object>) attributes.get("resource_access");
//
//            Collection<GrantedAuthority> authorities = new ArrayList<>();
//
//            if (resourceAccess != null) {
//                Map<String, Object> client =
//                        (Map<String, Object>) resourceAccess.get(
//                                userRequest.getClientRegistration().getClientId()
//                        );
//
//                if (client != null) {
//                    Collection<String> roles =
//                            (Collection<String>) client.get("roles");
//
//                    if (roles != null) {
//                        for (String role : roles) {
//                            authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
//                        }
//                    }
//                }
//            }
//
//            // keep default authorities + add roles
//            authorities.addAll(oAuth2User.getAuthorities());
//
//            return new DefaultOAuth2User(
//                    authorities,
//                    attributes,
//                    "preferred_username"
//            );
//        };
//    }

    @Bean
    public OAuth2UserService<OidcUserRequest, OidcUser> oidcUserService() {

        OidcUserService delegate = new OidcUserService();

        return userRequest -> {

            OidcUser oidcUser = delegate.loadUser(userRequest);

            Map<String, Object> claims = oidcUser.getClaims();

            Map<String, Object> resourceAccess =
                    (Map<String, Object>) claims.get("resource_access");


            Collection<GrantedAuthority> mappedAuthorities = new ArrayList<>(oidcUser.getAuthorities());

            if(resourceAccess == null)
                return new DefaultOidcUser(
                        mappedAuthorities,
                        oidcUser.getIdToken(),
                        oidcUser.getUserInfo(),
                        "preferred_username"
                );

            Map<String, Object> client =
                    (Map<String, Object>) resourceAccess.get(
                            CommonUtil.getKeyCloakClient()
                    );

            if(client != null) {
                mappedAuthorities.addAll(mapAuthorities(client));
            }

            Map<String, Object> realmManagement = (Map<String, Object>) resourceAccess.get(
                    "realm-management"
            );

            if(realmManagement != null) {
                mappedAuthorities.addAll(mapAuthorities(realmManagement));
            }

            return new DefaultOidcUser(
                    mappedAuthorities,
                    oidcUser.getIdToken(),
                    oidcUser.getUserInfo(),
                    "preferred_username"
            );
        };
    }

    private static List<SimpleGrantedAuthority> mapAuthorities(Map<String, Object> client) {
        Collection<String> roles =
                (Collection<String>) client.get("roles");

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        if(roles != null) {
            roles.forEach(role ->
                    authorities.add(
                            new SimpleGrantedAuthority("ROLE_" + role)
                    )
            );
        }

        return authorities;
    }

//    @Bean
//    public GrantedAuthoritiesMapper userAuthoritiesMapper() {
//        return (authorities) -> {
//            Set<GrantedAuthority> mappedAuthorities = new HashSet<>();
//            // Logic to extract roles from OidcUserAuthority/OAuth2UserAuthority and add as "ROLE_" prefixed SimpleGrantedAuthority
//            return mappedAuthorities;
//        };
//    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
