package com.example.oauth2_admin.service;

import com.example.oauth2_admin.dto.EndpointDto;
import com.example.oauth2_admin.dto.EndpointPermissionDto;
import com.example.oauth2_admin.dto.PermissionDto;
import com.example.oauth2_admin.dto.RolePermissionAssignDto;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;

import java.util.List;
import java.util.Map;

public interface PermissionService {

    List<PermissionDto> findAllPermissions(String roleName);

    Map<String, List<PermissionDto>> findAllPermissionsGroup();

    void saveRolePermission(RolePermissionAssignDto rolePermissionAssignDto, OAuth2AuthorizedClient authorizedClient);

    List<EndpointDto> findAllEndpoints();

}
