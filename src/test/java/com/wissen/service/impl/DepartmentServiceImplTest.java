package com.wissen.service.impl;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import com.wissen.repository.DepartmentRepository;
import com.wissen.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DepartmentServiceImplTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    private Employee head;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        head = new Employee();
        head.setId(1L);
        head.setName("Vijay Patil");
    }

    @Test
    void addDepartment_ShouldSaveDepartment() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(head));

        Department savedDept = new Department();
        savedDept.setId(10L);
        savedDept.setName("IT");
        savedDept.setHead(head);

        when(departmentRepository.save(any(Department.class))).thenReturn(savedDept);

        Department result = departmentService.addDepartment("IT", 1L);

        assertNotNull(result);
        assertEquals("IT", result.getName());
        assertEquals(head, result.getHead());
        verify(departmentRepository).save(any(Department.class));
    }

    @Test
    void addDepartment_ShouldThrowIfEmployeeNotFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> departmentService.addDepartment("IT", 1L));
        assertEquals("Employee not found", ex.getMessage());
    }
}
