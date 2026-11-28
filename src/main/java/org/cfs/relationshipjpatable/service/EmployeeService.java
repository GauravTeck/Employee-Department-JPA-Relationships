package org.cfs.relationshipjpatable.service;

import org.cfs.relationshipjpatable.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee( Integer id ,Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Integer id);
    Employee updateEmployeeById(Integer id, Employee employee);
    void deleteEmployeeById(Integer id);
}
