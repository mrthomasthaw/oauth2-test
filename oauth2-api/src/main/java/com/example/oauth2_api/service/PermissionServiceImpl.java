package com.example.oauth2_api.service;

import com.example.oauth2_api.dto.EndpointDto;
import com.example.oauth2_api.dto.PermissionDto;
import com.example.oauth2_api.entity.EndPoint;
import com.example.oauth2_api.entity.Permission;
import com.example.oauth2_api.repo.EndPointRepo;
import com.example.oauth2_api.repo.PermissionRepo;
import com.example.oauth2_api.repo.RolePermissionRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepo permissionRepo;

    private final RolePermissionRepo rolePermissionRepo;

    private final EndPointRepo endPointRepo;


    @Override
    public List<String> getPermissionByRoleList(List<String> roles) {
        return rolePermissionRepo.getDistinctPermissionByRoles(roles);
    }

    @Override
    public PermissionDto findByURI(String requestURI, String method) {
        EndPoint endPoint = endPointRepo.findByPathAndHttpMethod(requestURI, method);

        if(endPoint == null) throw new EntityNotFoundException("Endpoint not found");
        Permission permission = endPoint.getPermission();
        return new PermissionDto(permission);
    }

    @Override
    public void updateRole() {

    }

    @Override
    public void updatePermission() {

    }

    @Override
    public List<EndpointDto> findAllEndPoints() {
        return endPointRepo.findAll().stream().map(EndpointDto::new)
                .toList();
    }
}
