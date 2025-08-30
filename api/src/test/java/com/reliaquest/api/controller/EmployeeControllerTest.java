package com.reliaquest.api.controller;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper; // for JSON serialization

    private Employee emp1;
    private Employee emp2;

    @Before
    public void setup() {
        emp1 = Employee.builder().id("E001").employee_name("Snehal").employee_salary(85000).employee_age(32).build();
        emp2 = Employee.builder().id("E002").employee_name("Rohit").employee_salary(75000).employee_age(29).build();
    }

    @Test
    public void testGetAllEmployees() throws Exception {
        List<Employee> employees = Arrays.asList(emp1, emp2);
        when(employeeService.getAllEmployees()).thenReturn(employees);

        mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(employees.size()))
                .andExpect(jsonPath("$[0].employee_name").value("Snehal"))
                .andExpect(jsonPath("$[1].employee_name").value("Rohit"));
    }

    @Test
    public void testGetEmployeesByNameSearch() throws Exception {
        Employee emp3 = Employee.builder().id("E003").employee_name("Sneha").employee_salary(70000).employee_age(28).build();
        List<Employee> matchingEmployees = Arrays.asList(emp1, emp3);
        when(employeeService.getEmployeesByNameSearch("Sneh")).thenReturn(matchingEmployees);

        mockMvc.perform(get("/api/v1/employee/search/Sneh"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(matchingEmployees.size()))
                .andExpect(jsonPath("$[0].employee_name").value("Snehal"))
                .andExpect(jsonPath("$[1].employee_name").value("Sneha"));
    }

    @Test
    public void testGetEmployeeById() throws Exception {
        when(employeeService.getEmployeeById("E001")).thenReturn(emp1);

        mockMvc.perform(get("/api/v1/employee/E001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employee_name").value("Snehal"))
                .andExpect(jsonPath("$.employee_salary").value(85000));
    }

    @Test
    public void testGetHighestSalaryOfEmployees() throws Exception {
        when(employeeService.getHighestSalaryOfEmployees()).thenReturn(120000);

        mockMvc.perform(get("/api/v1/employee/highestSalary"))
                .andExpect(status().isOk())
                .andExpect(content().string("120000"));
    }

    @Test
    public void testGetTopTenHighestEarningEmployeeNames() throws Exception {
        List<String> topEmployees = Arrays.asList("Snehal", "Rohit", "Ankita");
        when(employeeService.getTopTenHighestEarningEmployeeNames()).thenReturn(topEmployees);

        mockMvc.perform(get("/api/v1/employee/topTenHighestEarningEmployeeNames"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(topEmployees.size()))
                .andExpect(jsonPath("$[0]").value("Snehal"))
                .andExpect(jsonPath("$[1]").value("Rohit"))
                .andExpect(jsonPath("$[2]").value("Ankita"));
    }

    @Test
    public void testCreateEmployee() throws Exception {
        Employee empInput = Employee.builder().employee_name("Ankita").employee_salary(60000).employee_age(28).build();
        Employee empOutput = Employee.builder().id("E003").employee_name("Ankita").employee_salary(60000).employee_age(28).build();

        when(employeeService.createEmployee("Ankita", 60000, 28)).thenReturn(empOutput);

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(empInput)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employee_name").value("Ankita"))
                .andExpect(jsonPath("$.id").value("E003"));
    }

    @Test
    public void testDeleteEmployeeById() throws Exception {
        when(employeeService.deleteEmployeeById("E002")).thenReturn("Deleted successfully");

        mockMvc.perform(delete("/api/v1/employee/E002"))
                .andExpect(status().isOk())
                .andExpect(content().string("Deleted successfully"));
    }
}
