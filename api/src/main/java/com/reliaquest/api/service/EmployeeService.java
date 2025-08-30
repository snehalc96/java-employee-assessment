package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static com.reliaquest.api.constants.Constants.*;

@Service
@Slf4j
public class EmployeeService implements IEmployeeService<Employee, Employee> {

    @Autowired
    private RestTemplate restTemplate;

    public List<Employee> getAllEmployees() {
        ResponseEntity<List<Employee>> responseEntity = null;
        try {
            responseEntity = restTemplate.exchange(
                    new URI(GET_EMPLOYEE_URL),
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<Employee>>() {}
            );
        } catch (URISyntaxException e) {
            log.error(e.getMessage());
        }
        log.info("Response for request={}",responseEntity.getBody());
        return responseEntity.getBody();
    }

    public List<Employee> getEmployeesByNameSearch(String searchString) {
        List<Employee> employeeList = getAllEmployees();
        log.info("Current Employee Size={}", employeeList.size());
        return employeeList.stream().filter(employee -> employee.getEmployee_name().toLowerCase().contains(searchString.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Employee getEmployeeById(String id) {
        ResponseEntity<EmployeeResponse> responseEntity= restTemplate.exchange(GET_EMPLOYEE_BY_ID,
                HttpMethod.GET,
                null,
                EmployeeResponse.class,
                id);
        log.info("Response={}", responseEntity.getBody().getEmployeesData());
        return responseEntity.getBody().getEmployeesData();
    }

    public Integer getHighestSalaryOfEmployees() {
       List<Employee> employeeList = getAllEmployees();
       // return highest salary of employee
        return employeeList.stream().max(Comparator.comparingInt(Employee::getEmployee_salary)).get().getEmployee_salary();
    }

    public List<String> getTopTenHighestEarningEmployeeNames() {
        List<Employee> employeeList = getAllEmployees();
        return employeeList.stream()
                .sorted((e1, e2) -> Integer.compare(e2.getEmployee_salary(), e1.getEmployee_salary())) // Sort in descending order by salary
                .limit(10) // Limit to top 10
                .map(Employee::getEmployee_name) // Map to employee names
                .collect(Collectors.toList());
    }

    public Employee createEmployee(String name, Integer salary, Integer age) {
        Employee employee = Employee.builder().
                employee_email(name)
                .employee_age(age)
                .employee_salary(salary)
                .build();
        ResponseEntity<EmployeeResponse> employeeResponseResponseEntity = restTemplate.exchange(CREATE_EMPLOYEE,
                HttpMethod.POST,
                new HttpEntity<>(employee),
                EmployeeResponse.class
        );
        log.info("Response after create={}", employeeResponseResponseEntity.getBody().getEmployeesData());
        return employeeResponseResponseEntity.getBody().getEmployeesData();
    }

    public String deleteEmployeeById(String id) {
        Employee employee = getEmployeeById(id);
        ResponseEntity<EmployeeResponse> employeeResponseResponseEntity = restTemplate.exchange(DELETE_EMPLOYEE,
                HttpMethod.DELETE,
                null,
                EmployeeResponse.class,
                id
        );
        if(employeeResponseResponseEntity.getStatusCode() == HttpStatus.OK)
            return employee.getEmployee_name();
        return "Employee Does Not Exist!!";
    }
}
