package com.wissen.Mapper;

import com.wissen.dto.DepartmentDTO;
import com.wissen.dto.EmployeeDTO;
import com.wissen.entity.Department;
import com.wissen.entity.Employee;

public class EntityMapper {
    public static EmployeeDTO toEmployeeDTO(Employee e) {
        if (e == null) return null;
        return new EmployeeDTO(
                e.getId(),
                e.getName(),
                e.getTitle(),
                e.getDepartment() != null ? e.getDepartment().getId() : null,
                e.getManager() != null ? e.getManager().getId() : null
        );
    }

    public static DepartmentDTO toDepartmentDTO(Department d) {
        if (d == null) return null;
        return new DepartmentDTO(
                d.getId(),
                d.getName(),
                d.getHead() != null ? d.getHead().getId() : null
        );
    }
}
