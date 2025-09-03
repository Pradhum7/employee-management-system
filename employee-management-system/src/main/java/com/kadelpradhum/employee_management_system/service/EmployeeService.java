package com.kadelpradhum.employee_management_system.service;

import com.kadelpradhum.employee_management_system.model.Employee;
import com.kadelpradhum.employee_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);
        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        return employeeRepository.save(existing);
    }

    public String deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
        return "Employee is deleted successfully";
    }

    public String deleteAllEmployee() {
        employeeRepository.deleteAll();
        return "All employee's are deleted successfully";
    }
}
