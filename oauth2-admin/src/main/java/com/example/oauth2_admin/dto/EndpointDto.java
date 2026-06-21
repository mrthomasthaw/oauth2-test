package com.example.oauth2_admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EndpointDto {

    private Long id;
    private String path;
    private String httpMethod;
    private String permissionName;
}
