package com.example.oauth2_api.dto;

import com.example.oauth2_api.entity.Permission;
import lombok.Data;

@Data
public class PermissionDto {

    private Long id;

    private String permissionName;

    private String uri;

    public PermissionDto(Permission permission) {
        this.id = permission.getId();
        this.permissionName = permission.getName();
    }
}
