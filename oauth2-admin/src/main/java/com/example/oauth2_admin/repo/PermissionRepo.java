package com.example.oauth2_admin.repo;


import com.example.oauth2_admin.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface PermissionRepo extends JpaRepository<Permission, Long> {

    List<Permission> findAllByNameIn(List<String> permissions);

    Optional<Permission> findByName(String permission);
}
