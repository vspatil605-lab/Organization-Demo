package com.wissen.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.wissen.entity.Department;
import com.wissen.entity.Employee;
import com.wissen.service.DepartmentService;

class DepartmentControllerTest {

    @Mock
    private DepartmentService departmentService;

    @InjectMocks
    private DepartmentController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void addDepartment_ShouldReturnDTO() throws Exception {
        Employee head = new Employee();
        head.setId(1L);

        Department department = new Department();
        department.setId(10L);
        department.setName("IT");
        department.setHead(head);

        when(departmentService.addDepartment("IT", 1L)).thenReturn(department);

        String body = "{\"name\":\"IT\",\"headId\":1}";

        mockMvc.perform(post("/departments/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10L))
                .andExpect(jsonPath("$.name").value("IT"))
                .andExpect(jsonPath("$.headId").value(1L));
    }
}
