package org.cfs.relationshipjpatable.controller;


import org.cfs.relationshipjpatable.entity.Department;
import org.cfs.relationshipjpatable.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service){
        this.service = service;
    }

    @PostMapping
    public Department saveDepartment(@RequestBody Department department){
        return service.saveDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments(){
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id){
        return service.getDepartmentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDepartmentById(@PathVariable Integer id) {
        service.deleteDepartmentById(id);
        return "Department deleted successfully with id: " + id;
    }
}
