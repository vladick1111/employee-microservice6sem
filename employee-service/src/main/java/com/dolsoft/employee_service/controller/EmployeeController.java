package com.dolsoft.employee_service.controller;

import com.dolsoft.employee_service.model.Employee;
import com.dolsoft.employee_service.model.Position;
import com.dolsoft.employee_service.service.EmployeeService;
import com.dolsoft.employee_service.client.PositionDiscoveryClient;
import com.dolsoft.employee_service.client.PositionRestTemplateClient;
import com.dolsoft.employee_service.client.PositionFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private PositionDiscoveryClient discoveryClient;

    @Autowired
    private PositionRestTemplateClient restTemplateClient;

    @Autowired
    private PositionFeignClient feignClient;
    
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return employee != null ? 
            ResponseEntity.ok(employee) : 
            ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(employeeService.createEmployee(employee));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, 
                                                  @RequestBody Employee employeeDetails) {
        Employee updated = employeeService.updateEmployee(id, employeeDetails);
        return updated != null ? 
            ResponseEntity.ok(updated) : 
            ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/test/discovery/{positionId}")
    public Position testDiscovery(@PathVariable Long positionId) {
        return discoveryClient.getPosition(positionId);
    }

    @GetMapping("/test/rest/{positionId}")
    public Position testRest(@PathVariable Long positionId) {
        return restTemplateClient.getPosition(positionId);
    }

    @GetMapping("/test/feign/{positionId}")
    public Position testFeign(@PathVariable Long positionId) {
        return feignClient.getPosition(positionId);
    }
}