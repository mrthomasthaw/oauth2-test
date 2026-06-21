package com.example.oauth2_admin.controller;

import com.example.oauth2_admin.dto.RolePermissionAssignDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class EmployeeController {

    private final RestTemplate restTemplate;

    @GetMapping("/")
    public String home(Model model) {
        return "index";
    }

    @GetMapping("/protected-page")
    public String protectedPage(@AuthenticationPrincipal OAuth2User principal, Model model) {
        model.addAttribute("loginUser", principal.getAttribute("name"));
        return "protected-page";
    }


//    @GetMapping("/get-employee")
//    @ResponseBody
//    public String getEmployee(@AuthenticationPrincipal OAuth2User principal, Model model) {
//        return "Get Employee";
//    }
//
//
//    @PreAuthorize("hasRole('ROLE_admin')")
//    @GetMapping("/create-employee")
//    public String createEmployee(@AuthenticationPrincipal OAuth2User principal, Model model, @RegisteredOAuth2AuthorizedClient("test-client2")
//        OAuth2AuthorizedClient authorizedClient) {
//
//        try{
//            Map<String, Object> user = new HashMap<>();
//
//            user.put("username", "user101");
//            user.put("email", "user101@gmail.com");
//            user.put("enabled", true);
//
//            HttpEntity<Object> entity =
//                    new HttpEntity<>(user, getHttpEntity(authorizedClient).getHeaders());
//
//            ResponseEntity<Object> response = restTemplate.exchange("http://localhost:9080/admin/realms/demo-realm/users", HttpMethod.POST,
//                    entity, Object.class);
//
//            System.out.println(response.getBody());
//        }
//        catch (Exception e){
//            e.printStackTrace();
//            throw e;
//        }
//
//        model.addAttribute("loginUser", principal.getAttribute("name"));
//        return "create-emp";
//    }

}
