package com.springboot.curd.application.EmployeeManagement.controller;

import com.springboot.curd.application.EmployeeManagement.entity.Employee;
import com.springboot.curd.application.EmployeeManagement.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/msg")
    public String getMessage(){
        return "This is Employee management service application";
    }

    @GetMapping("/emp/{id}")
    //EmployeeResponse Dto Class return
    public ResponseEntity<Employee> employeeFindById(@PathVariable Long id){
        Employee emp= employeeService.employeeFindById(id);
        return ResponseEntity.status(HttpStatus.OK).body(emp);
    }

    @PostMapping("/emp/save")
    //EmployeeResponse Dto Class return
    public Employee saveEmployees(@RequestBody Employee emp){  //EmployeeRequest dto Class send.
        return employeeService.saveEmployee(emp);
    }

    @GetMapping("/emp/findAll")
    //EmployeeResponse List Dto Class return
    public List<Employee> findAllEmployees(){
        return employeeService.findAllEmployees();
    }

    //put
    @PutMapping("/emp/update/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee) {
        System.out.println("Shankar");
        return employeeService.updateEmployee(id, employee);
    }
    //patch
    @PatchMapping("/emp/partial-update/{id}")
    public Employee updatePartialEmployee(@PathVariable Long id,
                                          @RequestBody Map<String, Object> updates) {
        System.out.println("Arukala Shankar");
        return employeeService.updatePartialEmployee(id, updates);
    }
    //delete
}
