package com.wissen.service;

import java.util.List;

import com.wissen.entity.Employee;

public interface EmployeeService {
    Employee addEmployee(Employee employee, Long managerId, Long departmentId);
    Employee moveEmployee(Long empId, Long newDeptId);
    List<Employee> getEmployeesByDepartment(Long deptId);
    List<Employee> getEmployeesByManager(Long managerId);
}
