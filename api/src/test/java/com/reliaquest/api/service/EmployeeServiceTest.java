package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeResponse;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import static com.reliaquest.api.constants.Constants.*;
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class EmployeeServiceTest {
    private List<Employee> employeeList = new ArrayList<>();

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private EmployeeService employeeService = new EmployeeService();

    @Before
    public void setup(){
        employeeList.add(Employee.builder()
                .id("E001")
                .employee_name("Snehal Chaudhari")
                .employee_salary(85000)
                .employee_age(32)
                .employee_title("Senior Developer")
                .employee_email("snehal.chaudhari@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E002")
                .employee_name("Rohit Sharma")
                .employee_salary(75000)
                .employee_age(29)
                .employee_title("Backend Engineer")
                .employee_email("rohit.sharma@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E003")
                .employee_name("Aditi Verma")
                .employee_salary(62000)
                .employee_age(27)
                .employee_title("Frontend Developer")
                .employee_email("aditi.verma@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E004")
                .employee_name("Vikram Desai")
                .employee_salary(92000)
                .employee_age(38)
                .employee_title("Tech Lead")
                .employee_email("vikram.desai@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E005")
                .employee_name("Neha Kulkarni")
                .employee_salary(58000)
                .employee_age(25)
                .employee_title("Software Engineer")
                .employee_email("neha.kulkarni@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E006")
                .employee_name("Aman Gupta")
                .employee_salary(110000)
                .employee_age(41)
                .employee_title("Project Manager")
                .employee_email("aman.gupta@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E007")
                .employee_name("Pooja Nair")
                .employee_salary(67000)
                .employee_age(30)
                .employee_title("QA Engineer")
                .employee_email("pooja.nair@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E008")
                .employee_name("Saurabh Patil")
                .employee_salary(78000)
                .employee_age(33)
                .employee_title("Database Administrator")
                .employee_email("saurabh.patil@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E009")
                .employee_name("Kiran Reddy")
                .employee_salary(56000)
                .employee_age(24)
                .employee_title("Junior Developer")
                .employee_email("kiran.reddy@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E010")
                .employee_name("Ankita Mehta")
                .employee_salary(98000)
                .employee_age(36)
                .employee_title("Solution Architect")
                .employee_email("ankita.mehta@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E011")
                .employee_name("Ravi Shinde")
                .employee_salary(65000)
                .employee_age(28)
                .employee_title("DevOps Engineer")
                .employee_email("ravi.shinde@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E012")
                .employee_name("Priya Das")
                .employee_salary(73000)
                .employee_age(31)
                .employee_title("Business Analyst")
                .employee_email("priya.das@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E013")
                .employee_name("Nikhil Joshi")
                .employee_salary(87000)
                .employee_age(35)
                .employee_title("Scrum Master")
                .employee_email("nikhil.joshi@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E014")
                .employee_name("Meera Iyer")
                .employee_salary(54000)
                .employee_age(23)
                .employee_title("Intern")
                .employee_email("meera.iyer@example.com")
                .build());

        employeeList.add(Employee.builder()
                .id("E015")
                .employee_name("Arjun Singh")
                .employee_salary(102000)
                .employee_age(39)
                .employee_title("Engineering Manager")
                .employee_email("arjun.singh@example.com")
                .build());
    }

    @Test
    public void testGetAllEmployees() throws URISyntaxException {
        getAllEmployees();
        List<Employee> allEmployeeData = employeeService.getAllEmployees();
        assertEquals(allEmployeeData.size(), employeeList.size());
        assertEquals(allEmployeeData, employeeList);
    }

    @Test
    public void testGetEmployeesByNameSearch() throws URISyntaxException {
        getAllEmployees();
        List<Employee> allEmployeeData = employeeService.getEmployeesByNameSearch("Sneh");
        assertEquals(allEmployeeData.get(0).getEmployee_name(), "Snehal Chaudhari");
    }

    @Test
    public void testGetEmployeeById() {
        EmployeeResponse response = getEmployeeById();
        Employee employee = employeeService.getEmployeeById("1");
        assertEquals(response.getEmployeesData(), employee);
    }

    @Test
    public void testGetHighestSalaryOfEmployees() throws URISyntaxException {
        getAllEmployees();
        Integer highestSalaryOfEmployee = employeeService.getHighestSalaryOfEmployees();
        assertEquals(highestSalaryOfEmployee, Integer.valueOf(110000));
    }

    @Test
    public void testGetTopTenHighestEarningEmployeeNames() throws URISyntaxException {
        getAllEmployees();
        List<String> topTenHighestEarningEmployeeNames = employeeService.getTopTenHighestEarningEmployeeNames();
        assertEquals(topTenHighestEarningEmployeeNames.size(), 10);
        assertEquals(topTenHighestEarningEmployeeNames.contains("Aman Gupta"), true);
        assertEquals(topTenHighestEarningEmployeeNames.contains("dulu"), false);
    }

    @Test
    public void testCreateEmployee(){
        Employee employee = Employee.builder()
                .employee_name("Reddy")
                .employee_salary(56000)
                .employee_age(20)
                .build();
        EmployeeResponse employeeResponse = EmployeeResponse.builder().employeesData(employee).status("Success").build();
        when(restTemplate.exchange(eq(CREATE_EMPLOYEE),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(EmployeeResponse.class))).thenReturn(new ResponseEntity<>(employeeResponse, HttpStatus.OK));

        Employee result = employeeService.createEmployee("Reddy", 56000,20);
        assertEquals(result, employee);
    }

    @Test
    public void testDeleteEmployee(){
        String id = "1";
        EmployeeResponse employeeResponse = getEmployeeById();
        when(restTemplate.exchange(eq(DELETE_EMPLOYEE),
                eq(HttpMethod.DELETE),
                eq(null),
                eq(EmployeeResponse.class),
                eq(id))).thenReturn(new ResponseEntity<>(employeeResponse, HttpStatus.OK));

        String result = employeeService.deleteEmployeeById("1");
        assertEquals(result, "Reddy");
    }


    private void getAllEmployees() throws URISyntaxException {
        List<Employee> employees = this.employeeList;
        when(restTemplate.exchange(
                eq(new URI(GET_EMPLOYEE_URL)),
                eq(HttpMethod.GET),
                eq(null),
                any(ParameterizedTypeReference.class))
        ).thenReturn(new ResponseEntity<>(employees, HttpStatus.OK));
    }

    private EmployeeResponse getEmployeeById() {
        String id ="1";
        EmployeeResponse employeeResponse = EmployeeResponse.builder().employeesData(
                Employee.builder()
                        .id("1")
                        .employee_name("Reddy")
                        .employee_salary(56000)
                        .employee_age(20)
                        .employee_title("Junior Developer")
                        .employee_email("reddy@example.com")
                        .build()
        ).build();
        when(restTemplate.exchange(
                eq(GET_EMPLOYEE_BY_ID),
                eq(HttpMethod.GET),
                eq(null),
                eq(EmployeeResponse.class),
                eq(id))
        ).thenReturn(new ResponseEntity<>(employeeResponse, HttpStatus.OK));
        return employeeResponse;
    }
}
