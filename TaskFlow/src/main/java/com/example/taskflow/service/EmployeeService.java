package com.example.taskflow.service;

import com.example.taskflow.dto.EmployeeDTO;
import com.example.taskflow.entity.Employee;
import com.example.taskflow.exception.EmployeeNotFoundException;
import com.example.taskflow.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(
            EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setEmployeeId(dto.getEmployeeId());
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setRole(dto.getRole());
        emp.setSkills(dto.getSkills());
        return employeeRepository.save(emp);
    }

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(id));
    }

    public Employee updateEmployee(Long id, EmployeeDTO dto) {
        Employee emp = getById(id);
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setRole(dto.getRole());
        emp.setSkills(dto.getSkills());
        return employeeRepository.save(emp);
    }

    public void deleteEmployee(Long id) {
        Employee emp = getById(id);
        employeeRepository.delete(emp);
    }

    @Transactional(readOnly = true)
    public List<Employee> getByDepartment(String dept) {
        return employeeRepository.findByDepartment(dept);
    }

    @Transactional(readOnly = true)
    public List<Employee> getBySkill(String skill) {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getSkills() != null
                        && e.getSkills().contains(skill))
                .toList();
    }
}