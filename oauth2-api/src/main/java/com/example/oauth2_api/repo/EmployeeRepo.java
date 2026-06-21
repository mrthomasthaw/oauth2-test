package com.example.oauth2_api.repo;

import com.example.oauth2_api.dto.EmployeeDto;
import com.example.oauth2_api.entity.Employee;
import com.example.oauth2_api.projection.EmployeeProjection;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    Employee findByKeycloakId(String keycloakId);

    @Query(value = """
            SELECT 
                id, email, department, st_x(location) As latitude, st_y(location) As longitude, 
                st_distance_sphere(location, st_GeomFromText(:gisData, 4326)) As distanceInMeters
            FROM employee
            WHERE 
                st_distance_sphere(location, st_GeomFromText(:gisData, 4326)) < :distance
            ORDER BY distanceInMeters ASC;
            """, nativeQuery = true)
    List<EmployeeProjection> searchEmployeesByLocation(@Param("gisData") String gisData, Double distance);

    //List<Employee> findAllByLocation(Point point);

}
