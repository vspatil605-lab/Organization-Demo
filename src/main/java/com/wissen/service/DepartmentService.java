package com.wissen.service;

import com.wissen.entity.Department;

public interface DepartmentService {
    Department addDepartment(String name, Long headId);
}
