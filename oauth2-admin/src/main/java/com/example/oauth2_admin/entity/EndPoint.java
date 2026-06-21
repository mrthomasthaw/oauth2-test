package com.example.oauth2_admin.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EndPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String path;

    private String httpMethod;

    @ManyToOne
    private Permission permission;
}
