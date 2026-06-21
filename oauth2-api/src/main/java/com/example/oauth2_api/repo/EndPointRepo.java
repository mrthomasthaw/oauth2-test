package com.example.oauth2_api.repo;

import com.example.oauth2_api.entity.EndPoint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EndPointRepo extends JpaRepository<EndPoint, Long> {

    EndPoint findByPathAndHttpMethod(String requestURI, String method);
}
