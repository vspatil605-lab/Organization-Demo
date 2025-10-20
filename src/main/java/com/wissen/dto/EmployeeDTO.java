package com.wissen.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String name;
    private String title;
    private Long departmentId;
    private Long managerId;
}
