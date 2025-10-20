package com.wissen.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wissen.Mapper.EntityMapper;
import com.wissen.dto.EmployeeDTO;
import com.wissen.entity.Employee;
import com.wissen.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) { this.employeeService = employeeService; }

    @PostMapping("/add")
    public EmployeeDTO addEmployee(@RequestBody EmployeeDTO dto) {
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setTitle(dto.getTitle());
        Employee saved = employeeService.addEmployee(e, dto.getManagerId(), dto.getDepartmentId());
        return EntityMapper.toEmployeeDTO(saved);
    }

    @PutMapping("/{id}/move")
    public EmployeeDTO moveEmployee(@PathVariable Long id, @RequestParam Long deptId) {
        Employee e = employeeService.moveEmployee(id, deptId);
        return EntityMapper.toEmployeeDTO(e);
    }

    @GetMapping("/manager/{managerId}")
    public List<EmployeeDTO> getEmployeesByManager(@PathVariable Long managerId) {
        return employeeService.getEmployeesByManager(managerId)
                .stream()
                .map(EntityMapper::toEmployeeDTO)
                .toList();
    }

    @GetMapping("/department/{deptId}")
    public List<EmployeeDTO> getEmployeesByDepartment(@PathVariable Long deptId) {
        return employeeService.getEmployeesByDepartment(deptId)
                .stream()
                .map(EntityMapper::toEmployeeDTO)
                .toList();
    }
}
