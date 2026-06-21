package com.example.oauth2_admin.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class RolePermission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    @ManyToOne
    private Permission permission;
}
