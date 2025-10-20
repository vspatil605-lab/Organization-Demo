package com.wissen.service.impl;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import com.wissen.repository.DepartmentRepository;
import com.wissen.repository.EmployeeRepository;
import com.wissen.service.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Department addDepartment(String name, Long headId) {
        Employee head = employeeRepository.findById(headId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department department = new Department();
        department.setName(name);
        department.setHead(head);
        head.setDepartment(department);

        return departmentRepository.save(department);
    }
}
