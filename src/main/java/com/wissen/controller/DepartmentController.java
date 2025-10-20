package com.wissen.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wissen.Mapper.EntityMapper;
import com.wissen.dto.DepartmentDTO;
import com.wissen.entity.Department;
import com.wissen.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) { this.departmentService = departmentService; }

    @PostMapping("/add")
    public DepartmentDTO addDepartment(@RequestBody DepartmentDTO departmentDTO) {
        Department d = departmentService.addDepartment(departmentDTO.getName(), departmentDTO.getHeadId());
        return EntityMapper.toDepartmentDTO(d);
    }
}

