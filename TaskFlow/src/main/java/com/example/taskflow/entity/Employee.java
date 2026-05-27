package com.example.taskflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import com.example.taskflow.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "employees")
public class Employee implements Comparable<Employee> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "EMP-[0-9]{3}",
            message = "EmployeeId must match EMP-XXX")
    @Column(unique = true, nullable = false)
    private String employeeId;

    @Column(nullable = false)
    private String name;

    @Email(message = "Invalid email format")
    @Column(unique = true, nullable = false)
    private String email;

    private String department;
    private String role;

    @ElementCollection
    @CollectionTable(
            name = "employee_skills",
            joinColumns = @JoinColumn(name = "employee_id")
    )
    @Column(name = "skill")
    private Set<String> skills = new HashSet<>();

    // Comparable — sort by name
    @Override
    public int compareTo(Employee other) {
        return this.name.compareTo(other.name);
    }

    // equals and hashCode — based on employeeId
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee emp = (Employee) o;
        return Objects.equals(employeeId, emp.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}