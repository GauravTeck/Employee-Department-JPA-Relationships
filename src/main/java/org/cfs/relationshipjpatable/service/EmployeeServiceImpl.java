
package org.cfs.relationshipjpatable.service;

import org.cfs.relationshipjpatable.entity.Department;
import org.cfs.relationshipjpatable.entity.Employee;
import org.cfs.relationshipjpatable.exception.ResourceNotFoundException;
import org.cfs.relationshipjpatable.repository.DepartmentRepository;
import org.cfs.relationshipjpatable.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // Save Employee
    @Override
    public Employee saveEmployee(Integer id, Employee employee) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found by id " + id));

        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    // Get All Employees
    @Override
    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();
    }

    // Get Employee By ID
    @Override
    public Employee getEmployeeById(Integer id) {

        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found by id " + id));
    }

    // Update Employee
    @Override
    public Employee updateEmployeeById(Integer id, Employee employee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found by id " + id));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        if (employee.getDepartment() != null
                && employee.getDepartment().getId() != null
                && employee.getDepartment().getId() != 0) {

            Integer departmentId = employee.getDepartment().getId();

            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Department not found by id " + departmentId));

            existingEmployee.setDepartment(department);
        }

        return employeeRepository.save(existingEmployee);
    }

    // Delete Employee
    @Override
    public void deleteEmployeeById(Integer id) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found by id " + id));

        employeeRepository.delete(existingEmployee);
    }
}
