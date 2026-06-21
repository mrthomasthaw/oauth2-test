package com.example.oauth2_api.controller;

import com.example.oauth2_api.dto.ApiResponse;
import com.example.oauth2_api.dto.EmployeeDto;
import com.example.oauth2_api.exception.ExternalApiCallException;
import com.example.oauth2_api.service.EmployeeService;
import com.example.oauth2_api.service.PermissionService;
import com.example.oauth2_api.util.CommonUtils;
import jakarta.persistence.EntityExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class EmployeeController {

    private final RestTemplate restTemplate;

    private final EmployeeService employeeService;

    private final PermissionService permissionService;


    @GetMapping("/hello-employee")
    public String helloEmployee() {
        return "Hello Employee";
    }


    //@PreAuthorize("hasRole('ROLE_admin')")
    @PostMapping("/create-employee")
    public ApiResponse<Long> createEmployee(@RequestBody EmployeeDto employeeDto) {
        try{
            return ApiResponse.success(employeeService.save(employeeDto));
        }
        catch (EntityExistsException e) {
            e.printStackTrace();
            throw e;
        }
        catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/update-employee/{id}")
    public ApiResponse<Void> updateEmployee(@RequestBody EmployeeDto employeeDto, @PathVariable("id") String keycloakId) throws Exception {
        try{
            employeeDto.setKeycloakId(keycloakId);
            employeeService.update(employeeDto);
            return ApiResponse.success(null);
        }
        catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @GetMapping("/get-employee")
    public ApiResponse<List<EmployeeDto>> getEmployee(Authentication authentication) {

        try{
//            ResponseEntity<EmployeeDto[]> response = restTemplate.exchange(CommonUtils.getUserUri(), HttpMethod.GET,
//                    CommonUtils.getHttpEntity(authentication), EmployeeDto[].class
//            );

//            if(response.getBody() == null)
//                return ApiResponse.success(Collections.emptyList());


            return ApiResponse.success(employeeService.findAll());
        }
        catch (HttpClientErrorException e) {
            e.printStackTrace();
            throw new ExternalApiCallException(HttpStatus.INTERNAL_SERVER_ERROR, "Error calling external api");
            //throw new HttpClientErrorException(e.getStatusCode(), "Getting error when calling external rest api");
        }
        catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @GetMapping("/find-employee-location")
    public ApiResponse<List<EmployeeDto>> findEmployeeLocation(@RequestBody EmployeeDto employeeDto) {
        return ApiResponse.success(employeeService.searchEmployeesByLocation(employeeDto));
    }


    @GetMapping("/evict-role-cache")
    public ApiResponse<String> evictRoleCache() {
        permissionService.updateRole();
        return ApiResponse.success("okay");
    }

    @GetMapping("/evict-permission-cache")
    public ApiResponse<String> evictPermissionCache() {
        permissionService.updatePermission();
        return ApiResponse.success("okay");
    }



}
 