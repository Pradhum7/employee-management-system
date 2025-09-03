package com.kadelpradhum.employee_management_system.controller;

import com.kadelpradhum.employee_management_system.model.Employee;
import com.kadelpradhum.employee_management_system.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmployees() {  // get the all employee data
        return employeeService.getAllEmployee();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {  //  get the single employee data
        return employeeService.getEmployeeById(id);
    }
    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) { // create new employee data
        return employeeService.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmloyeeById(@PathVariable Long id, @RequestBody Employee employee) {  //  update employee data
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable Long id) {  // delete the employee by id
        return employeeService.deleteEmployee(id);
    }

    @DeleteMapping
    public String deleteAllEmployee() {   // delete the all employees data
        return employeeService.deleteAllEmployee();
    }


}
