package com.example.oauth2_admin.dto;

import com.example.oauth2_admin.entity.EndPoint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EndpointPermissionDto {
    private String endpoint;
    private String httpMethod;
    private String permission;

    public EndpointPermissionDto(EndPoint endPoint) {
        this.endpoint = endPoint.getPath();
        this.httpMethod = endPoint.getHttpMethod();
        this.permission = endPoint.getPermission().getName();
    }
}
