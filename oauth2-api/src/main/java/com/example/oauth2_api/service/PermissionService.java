package com.example.oauth2_api.service;

import com.example.oauth2_api.dto.EndpointDto;
import com.example.oauth2_api.dto.PermissionDto;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface PermissionService {

    //Don't forget to implement cache eviction when updating role_permission table
    @Cacheable(value = "rolePermissions", key = "#roles.stream().sorted().collect(T(java.util.stream.Collectors).joining(','))")
    List<String> getPermissionByRoleList(List<String> roles);

    //Don't forget to implement cache eviction when updating end point table
    @Cacheable(value = "endpointPermission", key = "#requestURI + ':' + #method") // Cache the result by this parameter pair
    PermissionDto findByURI(String requestURI, String method);

    @CacheEvict(value = "rolePermissions", allEntries = true)
    void updateRole();

    @CacheEvict(value = "allEndpoints", allEntries = true)
    void updatePermission();

    @Cacheable(value = "allEndpoints")
    List<EndpointDto> findAllEndPoints();
}
