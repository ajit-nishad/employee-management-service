package com.theCuriousCoder.employee_management_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    private List<Employee> employeeList = new ArrayList<>();


    @PostMapping("/employee")
    public String addEmployee(@RequestBody Employee employee) {
        //employeeList.add(employee);
        employeeService.addEmployee(employee);
        return "Employee added successfully";
    }

    @GetMapping("/employee")
    public List<Employee> getAllEmployees() {
      return employeeService.getAllEmployee();
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeByid(@PathVariable int id) {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    @PutMapping("/employee/{id}")
    public void updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        employeeService.updateEmployee(id,updatedEmployee);

    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable int id) {

        employeeService.deleteEmployee(id);

    }


    @GetMapping("/employee/department/{department}")
    public List<Employee> getEmployeeByDepartment(
            @PathVariable String department) {
        return employeeService.getEmployeeByDepartment(department);
    }

    @PutMapping("employee/salary/{id}")
    public void incrementSalaryByPercentage(@PathVariable int id,@RequestParam int percentage){
        employeeService.incrementSalary(id, percentage);
        }
    }

