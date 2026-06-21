package com.example.oauth2_api.service;

import com.example.oauth2_api.dto.EmployeeDto;

import java.util.List;


public interface EmployeeService {

    Long save(EmployeeDto employeeDto);

    void update(EmployeeDto employeeDto);

    List<EmployeeDto> searchEmployeesByLocation(EmployeeDto employeeDto);

    List<EmployeeDto> findAll();
}
