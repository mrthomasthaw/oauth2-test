package com.example.oauth2_admin.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class RolePermissionAssignDto {

    private String roleName;
    private List<String> permissions = new ArrayList<>();
}
