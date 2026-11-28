package org.cfs.relationshipjpatable.repository;

import org.cfs.relationshipjpatable.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
