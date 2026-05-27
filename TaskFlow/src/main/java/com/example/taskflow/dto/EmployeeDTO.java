package com.example.taskflow.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
public class EmployeeDTO {

    @Pattern(regexp = "EMP-[0-9]{3}",
            message = "EmployeeId must match EMP-XXX")
    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100,
            message = "Name must be 2-100 characters")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    private String department;
    private String role;
    private Set<String> skills;

}