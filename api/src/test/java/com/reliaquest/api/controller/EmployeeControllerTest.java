package com.reliaquest.api.controller;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmployeeControllerTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @MockBean
    private EmployeeService employeeService; // mock service to satisfy context

    @Test
    public void testGetAllEmployees() {
        Employee emp1 = Employee.builder().id("E001").employee_name("Snehal").employee_salary(85000).employee_age(32).build();
        Employee emp2 = Employee.builder().id("E002").employee_name("Rohit").employee_salary(75000).employee_age(29).build();
        List<Employee> employees = Arrays.asList(emp1, emp2);

        when(employeeService.getAllEmployees()).thenReturn(employees);

        ResponseEntity<Employee[]> response = restTemplate.getForEntity("/api/v1/employee", Employee[].class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().length);
    }

    @Test
    public void testGetEmployeesByNameSearch() {
        // Sample employees
        Employee emp1 = Employee.builder().id("E001").employee_name("Snehal").employee_salary(85000).employee_age(32).build();
        Employee emp2 = Employee.builder().id("E003").employee_name("Sneha").employee_salary(70000).employee_age(28).build();
        List<Employee> matchingEmployees = Arrays.asList(emp1, emp2);

        // Mock the service method
        when(employeeService.getEmployeesByNameSearch("Sneh")).thenReturn(matchingEmployees);

        // Call the API endpoint
        ResponseEntity<Employee[]> response = restTemplate.getForEntity(
                "/api/v1/employee/search/Sneh", Employee[].class);

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().length);
        assertEquals("Snehal", response.getBody()[0].getEmployee_name());
        assertEquals("Sneha", response.getBody()[1].getEmployee_name());
    }

    @Test
    public void testGetEmployeeById() {
        Employee emp = Employee.builder().id("E001").employee_name("Snehal").employee_salary(85000).employee_age(32).build();
        when(employeeService.getEmployeeById("E001")).thenReturn(emp);

        ResponseEntity<Employee> response = restTemplate.getForEntity("/api/v1/employee/E001", Employee.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Snehal", response.getBody().getEmployee_name());
    }

    @Test
    public void testGetHighestSalaryOfEmployees() {
        // Mock service
        when(employeeService.getHighestSalaryOfEmployees()).thenReturn(120000);

        // Call endpoint
        ResponseEntity<Integer> response = restTemplate.getForEntity(
                "/api/v1/employee/highestSalary", Integer.class);

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(Integer.valueOf(120000), response.getBody());
    }

    @Test
    public void testGetTopTenHighestEarningEmployeeNames() {
        // Mock service
        List<String> topEmployees = Arrays.asList("Snehal", "Rohit", "Ankita");
        when(employeeService.getTopTenHighestEarningEmployeeNames()).thenReturn(topEmployees);

        // Call endpoint
        ResponseEntity<String[]> response = restTemplate.getForEntity(
                "/api/v1/employee/topTenHighestEarningEmployeeNames", String[].class);

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3, response.getBody().length);
        assertEquals("Snehal", response.getBody()[0]);
    }

    @Test
    public void testCreateEmployee() {
        Employee empInput = Employee.builder().employee_name("Ankita").employee_salary(60000).employee_age(28).build();
        Employee empOutput = Employee.builder().id("E003").employee_name("Ankita").employee_salary(60000).employee_age(28).build();

        when(employeeService.createEmployee("Ankita", 60000, 28)).thenReturn(empOutput);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Employee> request = new HttpEntity<>(empInput, headers);

        ResponseEntity<Employee> response = restTemplate.postForEntity("/api/v1/employee", request, Employee.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Ankita", response.getBody().getEmployee_name());
    }

    @Test
    public void testDeleteEmployeeById() {
        when(employeeService.deleteEmployeeById("E002")).thenReturn("Deleted successfully");

        ResponseEntity<String> response = restTemplate.exchange("/api/v1/employee/E002", HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Deleted successfully", response.getBody());
    }

}
