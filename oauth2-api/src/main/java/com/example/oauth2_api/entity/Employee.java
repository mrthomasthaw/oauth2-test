package com.example.oauth2_api.entity;

import com.example.oauth2_api.converter.PointToWBConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;


@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String keycloakId;
    private String name;
    private String email;
    private Boolean enabled;
    private String department;
    private String role;

    @Column(columnDefinition = "POINT SRID 4326")
    private Point location;

}
