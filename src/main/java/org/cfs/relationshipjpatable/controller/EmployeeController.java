package org.cfs.relationshipjpatable.controller;

import org.cfs.relationshipjpatable.entity.Employee;
import org.cfs.relationshipjpatable.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Save Employee
    @PostMapping("/department/{departmentId}")
    public Employee saveEmployee(
            @PathVariable Integer departmentId,
            @RequestBody Employee employee) {

        return employeeService.saveEmployee(departmentId, employee);
    }

    // Get All Employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return employeeService.getEmployeeById(id);
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployeeById(
            @PathVariable Integer id,
            @RequestBody Employee employee) {

        return employeeService.updateEmployeeById(id, employee);
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable Integer id) {

        employeeService.deleteEmployeeById(id);

        return "Employee deleted successfully with id: " + id;
    }
}