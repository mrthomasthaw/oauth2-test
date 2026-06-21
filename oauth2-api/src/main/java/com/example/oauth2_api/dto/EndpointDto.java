package com.example.oauth2_api.dto;

import com.example.oauth2_api.entity.EndPoint;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class EndpointDto {

    private String path;
    private String method;
    private String permission;

    public EndpointDto(EndPoint endPoint) {
        this.path = endPoint.getPath();
        this.method = endPoint.getHttpMethod();
        this.permission = endPoint.getPermission().getName();
    }
}
