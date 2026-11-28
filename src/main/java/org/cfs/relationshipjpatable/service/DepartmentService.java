package org.cfs.relationshipjpatable.service;

import org.cfs.relationshipjpatable.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department saveDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(Integer id);
    void deleteDepartmentById(Integer id);
}
