package com.example.oauth2_admin.repo;


import com.example.oauth2_admin.entity.EndPoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EndPointRepo extends JpaRepository<EndPoint, Long> {

    Optional<EndPoint> findByPathAndHttpMethod(String requestURI, String method);
}
