package com.example.oauth2_api.repo;

import com.example.oauth2_api.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepo extends JpaRepository<Permission, Long> {
}
