package com.duru.bebka_spring.service;

import com.duru.bebka_spring.model.Employee;
import com.duru.bebka_spring.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeIRepository) {
        this.employeeRepository = employeeIRepository;
    }

    public Employee addEmployee(Employee employee)
    {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    public Employee updateEmployee(long employeeid,String employeeName,String employeeMail)
    {
        Employee employee= employeeRepository.findById(employeeid) .orElseThrow(() -> new RuntimeException(" Böyle bir çalışan yok"));
        employee.setName(employeeName);
        employee.setEmail(employeeMail);
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long employeeId)
    {
        Employee employee= employeeRepository.findById(employeeId) .orElseThrow(() -> new RuntimeException("Böyle bir çalışan yok"));
        employeeRepository.delete(employee);
    }


    public List<Employee> findByName(String name) {
        return employeeRepository.findByNameContaining(name);
    }

    public List<Employee> findByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public List<Employee> getEmployeesWithSalaryGreaterThan(float amount){
        return employeeRepository.getEmployeesWithSalaryGreaterThan(amount);
    }

    public List<Employee> getEmployeesByDepartmentNative(String dept){
        return employeeRepository.getEmployeesByDepartmentNative(dept);
    }
}