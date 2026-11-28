package org.cfs.relationshipjpatable.repository;

import org.cfs.relationshipjpatable.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
