package com.example.oauth2_api.service;

import com.example.oauth2_api.entity.Employee;
import com.example.oauth2_api.dto.EmployeeDto;
import com.example.oauth2_api.projection.EmployeeProjection;
import com.example.oauth2_api.repo.EmployeeRepo;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.awt.PointShapeFactory;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Location;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;

    private final GeometryFactory geometryFactory;

    @Override
    public Long save(EmployeeDto employeeDto) {
        System.out.println("Employee Dto " + employeeDto.getKeycloakId());
        Employee entity = employeeRepo.findByKeycloakId(employeeDto.getKeycloakId());

        if(entity == null) { // create
            entity = prepareNewEmployeeEntity(employeeDto);
        }
        else
            throw new EntityExistsException("Entity exists with id " + employeeDto.getKeycloakId());

        employeeRepo.save(entity);

        return entity.getId();
    }

    @Override
    public void update(EmployeeDto employeeDto) {
        System.out.println("Employee Dto " + employeeDto.getKeycloakId());
        Employee entity = employeeRepo.findByKeycloakId(employeeDto.getKeycloakId());

        if(entity != null) { // update
            entity.setDepartment(employeeDto.getDepartment());

            if(employeeDto.getEmail() != null && ! employeeDto.getEmail().isBlank())
                entity.setEmail(employeeDto.getEmail());

            entity.setRole(employeeDto.getRole());
            entity.setEnabled(employeeDto.getEnabled());
            entity.setLocation(createPoint(employeeDto.getLatitude(), employeeDto.getLongitude()));
        }
        else
            throw new EntityNotFoundException("Entity not found");

        employeeRepo.save(entity);
    }

    @Override
    public List<EmployeeDto> searchEmployeesByLocation(EmployeeDto employeeDto) {
        Point point = createPoint(employeeDto.getLatitude(), employeeDto.getLongitude());
        String gisPoint = "Point(:lat :long)";
        gisPoint = gisPoint.replace(":lat", employeeDto.getLatitude().toString());
        gisPoint = gisPoint.replace(":long", employeeDto.getLongitude().toString());
        return employeeRepo.searchEmployeesByLocation(gisPoint, employeeDto.getDistanceWithin())
                .stream()
                .map(this::toEmployeeDto).toList();

    }

    private EmployeeDto toEmployeeDto(EmployeeProjection e) {
        EmployeeDto dto = new EmployeeDto();
        dto.setDepartment(e.getDepartment());
        dto.setEmail(e.getEmail());
        dto.setRole(e.getRole());
        dto.setEnabled(e.getEnabled());
        dto.setLatitude(e.getLatitude());
        dto.setLongitude(e.getLongitude());
        return dto;
    }

    private EmployeeDto toEmployeeDto(Employee e) {
        EmployeeDto dto = new EmployeeDto();
        dto.setDepartment(e.getDepartment());
        dto.setKeycloakId(e.getKeycloakId());
        dto.setEmail(e.getEmail());
        dto.setRole(e.getRole());
        dto.setEnabled(e.getEnabled());
        dto.setLatitude(e.getLocation() != null ? e.getLocation().getCoordinate().getX() : 0.0);
        dto.setLongitude(e.getLocation() != null ? e.getLocation().getCoordinate().getY() : 0.0);
        return dto;
    }

    @Override
    public List<EmployeeDto> findAll() {
        return employeeRepo.findAll()
                .stream()
                .map(this::toEmployeeDto).toList();
    }

    private Point createPoint(Double latitude, Double longitude) {
        if(latitude == null || longitude == null) return null;

        Point point = geometryFactory.createPoint(
                new Coordinate(longitude, latitude)
        );

        point.setSRID(4326);
        return point;
    }

    private Employee prepareNewEmployeeEntity(EmployeeDto employeeDto) {
        return Employee.builder()
                        .email(employeeDto.getEmail())
                        .name(employeeDto.getUserName())
                        .keycloakId(employeeDto.getKeycloakId())
                        .enabled(employeeDto.getEnabled())
                        .build();
    }
}
