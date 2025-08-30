package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;

import java.util.List;

public interface IEmployeeService<Entity, Input> {
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByNameSearch(String searchString);
    Employee getEmployeeById(String id);
    Integer getHighestSalaryOfEmployees();
    List<String> getTopTenHighestEarningEmployeeNames();
    Employee createEmployee(String name, Integer salary, Integer age);
    String deleteEmployeeById(String id);
}
