package com.wissen.repository;

import com.wissen.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Get all employees reporting to a specific manager
    List<Employee> findByManagerId(Long managerId);

    // Get all employees belonging to a specific department
    List<Employee> findByDepartmentId(Long departmentId);
}

