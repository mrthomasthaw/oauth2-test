package com.example.oauth2_admin.service;

import com.example.oauth2_admin.dto.EndpointDto;
import com.example.oauth2_admin.dto.EndpointPermissionDto;
import com.example.oauth2_admin.dto.PermissionDto;
import com.example.oauth2_admin.dto.RolePermissionAssignDto;
import com.example.oauth2_admin.entity.EndPoint;
import com.example.oauth2_admin.entity.Permission;
import com.example.oauth2_admin.entity.RolePermission;
import com.example.oauth2_admin.repo.EndPointRepo;
import com.example.oauth2_admin.repo.PermissionRepo;
import com.example.oauth2_admin.repo.RolePermissionRepo;
import com.example.oauth2_admin.util.CommonUtil;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepo permissionRepo;

    private final RolePermissionRepo rolePermissionRepo;

    private final RestTemplate restTemplate;

    private final EndPointRepo endPointRepo;

    @Override
    public List<PermissionDto> findAllPermissions(String roleName) {

        if(roleName != null && ! roleName.isBlank()) {
            return rolePermissionRepo.findAllByRoleName(roleName)
                    .stream()
                    .map(PermissionDto::new)
                    .toList();
        }

        return permissionRepo.findAll()
                .stream()
                .map(PermissionDto::new)
                .toList();
    }

    @Override
    public Map<String, List<PermissionDto>> findAllPermissionsGroup() {
        List<PermissionDto> permissions = permissionRepo.findAll()
                .stream()
                .map(PermissionDto::new)
                .toList();

        return permissions
                .stream()
                .collect(Collectors.groupingBy(PermissionDto::getMenuGroup));

    }

    @Override
    public void saveRolePermission(RolePermissionAssignDto rolePermissionAssignDto, OAuth2AuthorizedClient authorizedClient) {
        try {
            rolePermissionRepo.deleteAllByRoleName(rolePermissionAssignDto.getRoleName());

            List<RolePermission> rolePermissions = new ArrayList<>();
            permissionRepo.findAllByNameIn(rolePermissionAssignDto.getPermissions())
                    .forEach(p -> {
                        var rolePermission = new RolePermission();
                        rolePermission.setRoleName(rolePermissionAssignDto.getRoleName());
                        rolePermission.setPermission(p);
                        rolePermissions.add(rolePermission);
                    });


            rolePermissionRepo.saveAll(rolePermissions);

            HttpEntity<Object> entity =
                    new HttpEntity<>(CommonUtil.getHttpEntity(authorizedClient).getHeaders());

            var response  = restTemplate.exchange(CommonUtil.getRestApiAddress() + "/evict-role-cache", HttpMethod.GET,
                    entity, String.class);

            System.out.println(response.getBody());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<EndpointDto> findAllEndpoints() {
        return endPointRepo.findAll()
                .stream()
                .map(this::toEndpointDto)
                .collect(Collectors.toList());
    }


    private EndpointDto toEndpointDto(EndPoint endpoint) {
        return EndpointDto.builder()
                .id(endpoint.getId())
                .path(endpoint.getPath())
                .httpMethod(endpoint.getHttpMethod())
                .permissionName(endpoint.getPermission() != null
                        ? endpoint.getPermission().getName()
                        : null)
                .build();
    }
}
