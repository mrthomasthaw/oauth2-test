package com.example.oauth2_admin.dto;

import com.example.oauth2_admin.entity.Permission;
import com.example.oauth2_admin.entity.RolePermission;
import lombok.Data;

@Data
public class PermissionDto {

    private Long id;

    private String name;

    private String menuName;

    private String menuGroup;

    private String description;

    public PermissionDto(Permission permission) {
        this.id = permission.getId();
        this.name = permission.getName();
        this.menuName = permission.getMenuName();
        this.description = permission.getDescription();
        this.menuGroup = permission.getMenuGroup();
    }

    public PermissionDto(RolePermission rolePermission) {
        this.id = rolePermission.getId();
        this.name = rolePermission.getPermission().getName();
        this.menuName = rolePermission.getPermission().getMenuName();
        this.description = rolePermission.getPermission().getDescription();
        this.menuGroup = rolePermission.getPermission().getMenuGroup();
    }
}
