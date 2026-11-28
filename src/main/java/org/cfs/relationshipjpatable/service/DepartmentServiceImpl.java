package org.cfs.relationshipjpatable.service;


import org.cfs.relationshipjpatable.entity.Department;
import org.cfs.relationshipjpatable.exception.ResourceNotFoundException;
import org.cfs.relationshipjpatable.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {


    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }


    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }


    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }


    @Override
    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Department not found by id" + id));
    }

    @Override
    public void deleteDepartmentById(Integer id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found by id " + id));

        departmentRepository.delete(department);
    }
}
