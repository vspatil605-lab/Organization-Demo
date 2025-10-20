package com.wissen.service.impl;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import com.wissen.repository.DepartmentRepository;
import com.wissen.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;
    private Department department;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        department = new Department();
        department.setId(1L);
        department.setName("IT");

        employee = new Employee();
        employee.setId(5L);
        employee.setName("Rahul Verma");
        employee.setTitle("Developer");
    }

    @Test
    void addEmployee_ShouldSaveEmployee() {
        when(employeeRepository.findById(2L)).thenReturn(Optional.of(new Employee())); // manager
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        Employee saved = employeeService.addEmployee(employee, 2L, 1L);

        assertNotNull(saved);
        assertEquals("Rahul Verma", saved.getName());
        verify(employeeRepository).save(employee);
    }

    @Test
    void moveEmployee_ShouldThrowIfManagerDeptMismatch() {
        Department dept1 = new Department();
        dept1.setId(1L);
        dept1.setName("IT");

        Department dept2 = new Department();
        dept2.setId(2L);
        dept2.setName("HR");

        Employee manager = new Employee();
        manager.setId(10L);
        manager.setName("Rohit");
        manager.setDepartment(dept1);

        Employee emp = new Employee();
        emp.setId(20L);
        emp.setName("Rahul");
        emp.setManager(manager);
        emp.setDepartment(dept2); // Employee belongs to HR

        when(employeeRepository.findById(20L)).thenReturn(Optional.of(emp));
        when(departmentRepository.findById(2L)).thenReturn(Optional.of(dept2));
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> employeeService.moveEmployee(20L, 2L));

        assertEquals("Employee's manager must belong to the same department", exception.getMessage());
    }


    @Test
    void getEmployeesByManager_ShouldReturnList() {
        when(employeeRepository.findByManagerId(2L)).thenReturn(List.of(employee));

        List<Employee> list = employeeService.getEmployeesByManager(2L);

        assertEquals(1, list.size());
    }

    @Test
    void getEmployeesByDepartment_ShouldReturnList() {
        when(employeeRepository.findByDepartmentId(1L)).thenReturn(List.of(employee));

        List<Employee> list = employeeService.getEmployeesByDepartment(1L);

        assertEquals(1, list.size());
    }
}
