package com.example.oauth2_api.dto;

import lombok.Data;

@Data
public class EmployeeDto {

    private String keycloakId;

    private String userName;

    private String firstName;

    private String lastName;

    private String email;

    private Boolean enabled;

    private String department;

    private String role;

    private String locationCoordinate;

    private Double latitude;

    private Double longitude;

    private Double distanceWithin;
}
