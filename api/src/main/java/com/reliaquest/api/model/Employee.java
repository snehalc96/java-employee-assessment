package com.reliaquest.api.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    private String id;

    @NotBlank(message = "Name cannot be blank")
    private String employee_name;

    @NotNull(message = "Salary is required")
    @Min(value = 1, message = "Salary must be greater than zero")
    private Integer employee_salary;

    @NotNull(message = "Age is required")
    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 75, message = "Age cannot be more than 75")
    private Integer employee_age;

    @NotBlank(message = "Title cannot be blank")
    private String employee_title;

    private String employee_email;
}
