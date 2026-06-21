package com.example.oauth2_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.http.HttpMethod;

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
