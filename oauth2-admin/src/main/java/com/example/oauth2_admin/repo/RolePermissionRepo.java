package com.example.oauth2_admin.repo;


import com.example.oauth2_admin.entity.Permission;
import com.example.oauth2_admin.entity.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RolePermissionRepo extends JpaRepository<RolePermission, Long> {

    @Query(value = """
        SELECT DISTINCT(p.name) FROM role_permission rp
        INNER JOIN permission p ON rp.permission_id = p.Id
        WHERE rp.role_name IN (:roles);
    """, nativeQuery = true)
    List<String> getDistinctPermissionByRoles(@Param("roles") List<String> roles);

    List<RolePermission> findAllByRoleName(String roleName);

    void deleteAllByRoleName(String roleName);
}
