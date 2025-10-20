package com.wissen.repository;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest  // Spins up in-memory H2 database and configures Spring Data JPA
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    void testFindByManagerId() {
        // Arrange
        Employee manager = new Employee();
        manager.setName("Vijay Patil");
        manager.setTitle("Manager");
        manager = employeeRepository.save(manager);

        Employee e1 = new Employee();
        e1.setName("Rohit Sharma");
        e1.setTitle("Developer");
        e1.setManager(manager);
        employeeRepository.save(e1);

        Employee e2 = new Employee();
        e2.setName("Anita Desai");
        e2.setTitle("Tester");
        e2.setManager(manager);
        employeeRepository.save(e2);

        // Act
        List<Employee> results = employeeRepository.findByManagerId(manager.getId());

        // Assert
        assertEquals(2, results.size());
        assertTrue(results.stream().anyMatch(e -> e.getName().equals("Rohit Sharma")));
        assertTrue(results.stream().anyMatch(e -> e.getName().equals("Anita Desai")));
    }

    @Test
    void testFindByDepartmentId() {
        Department dept = new Department();
        dept.setName("Finance");
        departmentRepository.save(dept);

        Employee e1 = new Employee();
        e1.setName("Suresh Patil");
        e1.setDepartment(dept);
        employeeRepository.save(e1);

        List<Employee> results = employeeRepository.findByDepartmentId(dept.getId());

        assertEquals(1, results.size());
        assertEquals("Suresh Patil", results.get(0).getName());
    }
}
