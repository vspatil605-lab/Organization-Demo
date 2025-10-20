package com.wissen.service.impl;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import com.wissen.repository.DepartmentRepository;
import com.wissen.repository.EmployeeRepository;
import com.wissen.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Employee addEmployee(Employee employee, Long managerId, Long departmentId) {
        if (managerId != null) {
            Employee manager = employeeRepository.findById(managerId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
            employee.setManager(manager);
        }

        if (departmentId != null) {
            Department dept = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDepartment(dept);
        }

        return employeeRepository.save(employee);
    }

    @Override
    public Employee moveEmployee(Long employeeId, Long newDeptId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        Department newDept = departmentRepository.findById(newDeptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        if (employee.getManager() != null && !employee.getManager().getDepartment().getId().equals(newDeptId)) {
        	throw new IllegalArgumentException("Employee's manager must belong to the same department");
        }

        employee.setDepartment(newDept);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getEmployeesByManager(Long managerId) {
        return employeeRepository.findByManagerId(managerId);
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Long deptId) {
        return employeeRepository.findByDepartmentId(deptId);
    }
}
