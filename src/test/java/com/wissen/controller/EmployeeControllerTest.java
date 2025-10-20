package com.wissen.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.wissen.entity.Employee;
import com.wissen.service.EmployeeService;

class EmployeeControllerTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void addEmployee_ShouldReturnDTO() throws Exception {
        Employee employee = new Employee();
        employee.setId(5L);
        employee.setName("Rahul Verma");

        when(employeeService.addEmployee(any(Employee.class), any(), any())).thenReturn(employee);

        String body = "{\"name\":\"Rahul Verma\",\"title\":\"Developer\",\"departmentId\":1,\"managerId\":2}";

        mockMvc.perform(post("/employees/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5L))
                .andExpect(jsonPath("$.name").value("Rahul Verma"));
    }

    @Test
    void moveEmployee_ShouldReturnDTO() throws Exception {
        Employee employee = new Employee();
        employee.setId(5L);
        employee.setName("Rahul Verma");

        when(employeeService.moveEmployee(5L, 1L)).thenReturn(employee);

        mockMvc.perform(put("/employees/5/move?deptId=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5L));
    }

    @Test
    void getEmployeesByManager_ShouldReturnList() throws Exception {
        Employee employee = new Employee();
        employee.setId(5L);
        employee.setName("Rahul Verma");

        when(employeeService.getEmployeesByManager(2L)).thenReturn(List.of(employee));

        mockMvc.perform(get("/employees/manager/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(5L));
    }

    @Test
    void getEmployeesByDepartment_ShouldReturnList() throws Exception {
        Employee employee = new Employee();
        employee.setId(5L);
        employee.setName("Rahul Verma");

        when(employeeService.getEmployeesByDepartment(1L)).thenReturn(List.of(employee));

        mockMvc.perform(get("/employees/department/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(5L));
    }
}
