package com.dolsoft.employee_service.service;

import com.dolsoft.employee_service.model.Employee;
import com.dolsoft.employee_service.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }
    
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee != null) {
            employee.setFullName(employeeDetails.getFullName());
            employee.setBirthDate(employeeDetails.getBirthDate());
            employee.setPhone(employeeDetails.getPhone());
            employee.setAddress(employeeDetails.getAddress());
            return employeeRepository.save(employee);
        }
        return null;
    }
    
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}