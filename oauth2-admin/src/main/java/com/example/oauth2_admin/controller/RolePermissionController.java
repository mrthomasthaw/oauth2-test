package com.example.oauth2_admin.controller;

import com.example.oauth2_admin.dto.EndpointDto;
import com.example.oauth2_admin.dto.EndpointPermissionDto;
import com.example.oauth2_admin.dto.PermissionDto;
import com.example.oauth2_admin.dto.RolePermissionAssignDto;
import com.example.oauth2_admin.service.PermissionService;
import com.example.oauth2_admin.util.CommonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class RolePermissionController {

    private final PermissionService permissionService;

    private final RestTemplate restTemplate;

    @GetMapping("/get-permissions")
    @ResponseBody
    public List<PermissionDto> getPermissions(@RequestParam(name = "roleName", required = false) String roleName) {

        return permissionService.findAllPermissions(roleName);
    }

    @GetMapping("/get-endpoints")
    @ResponseBody
    public List<EndpointDto> getEndpoints() {

        return permissionService.findAllEndpoints();
    }


    @GetMapping("/get-permission-group")
    @ResponseBody
    public Map<String, List<PermissionDto>> getAllPermissionGroup() {
        return permissionService.findAllPermissionsGroup();
    }


    @GetMapping("/assign-role-permission")
    public String rolePermission(Model model, @RegisteredOAuth2AuthorizedClient("oauth2-web-based-client")
            OAuth2AuthorizedClient authorizedClient) {

        try {

            var httpHeaders = new HttpHeaders();
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);

            httpHeaders.setBearerAuth(authorizedClient.getAccessToken().getTokenValue());
            var httpEntity = new HttpEntity<>(httpHeaders);

            var roleResponse = restTemplate.exchange(CommonUtil.getRoleClientUri(), HttpMethod.GET, httpEntity, new ParameterizedTypeReference<List<Map<String, Object>>>() {});

            List<Map<String, Object>> roles = roleResponse.getBody();
            List<String> roleList = new ArrayList<>();
            if(roles != null) {
                roleList = roles.stream()
                        .map(r -> r.get("name").toString())
                        .toList();
            }

            model.addAttribute("roles", roleList);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("rolePermissionAssignDto", new RolePermissionAssignDto());
        return "role-permission";
    }


    @PostMapping("/assign-role-permission")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> assignRolePermission(@RequestBody RolePermissionAssignDto rolePermissionAssignDto,
                                                                    @RegisteredOAuth2AuthorizedClient("oauth2-web-based-client") OAuth2AuthorizedClient authorizedClient) {

        try {
            permissionService.saveRolePermission(rolePermissionAssignDto, authorizedClient);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok().body(Map.of("code", HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "message", "some error occurred"));
        }

        return ResponseEntity.ok().body(Map.of("code", HttpStatus.OK.value(),
                "message", "success"));
    }


}
