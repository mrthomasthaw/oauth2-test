package com.example.oauth2_api.projection;

import org.locationtech.jts.geom.Point;

public interface EmployeeProjection {

    String getKeycloakId();

    String getName();

    String getEmail();

    Boolean getEnabled();

    String getDepartment();

    String getRole();

    Double getLatitude();

    Double getLongitude();
}
