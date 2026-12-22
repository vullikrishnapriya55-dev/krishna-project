package com.example.deptmgmtsystem.controller;

import com.example.deptmgmtsystem.Dto.EmployeeResponseDto;
import com.example.deptmgmtsystem.entity.employee;
import com.example.deptmgmtsystem.service.employeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/employees")
@RestController

public class employeeController {
    private final employeeService empService;

    @PostMapping
    public ResponseEntity<employee> addEmployee(@RequestBody employee employee) {

        return empService.addEmployee(employee);
    }

    // 2. GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<employee>> getAllEmp() {

        return empService.getAllEmp();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<employee> getEmpById(@PathVariable Long id) {

        return empService.getEmpById(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<employee> UpdateEmpById(
            @Valid @RequestBody employee employee,
            @PathVariable Long id) {

        return empService.UpdateEmpById(employee, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpById(@PathVariable Long id) {
      empService.deleteEmpById(id);
       return ResponseEntity.noContent().build();
    }
    // TASK 4 - DEPARTMENT WISE EMPLOYEES
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<EmployeeResponseDto>>
    getEmployeesByDepartment(@PathVariable Long departmentId) {

        return empService.getEmployeesByDepartment(departmentId);
    }

    // TASK 5 - ACTIVE TOP PAID EMPLOYEES
    @GetMapping("/active/top-paid")
    public ResponseEntity<List<EmployeeResponseDto>>
    getActiveTopPaidEmployees(
            @RequestParam Long minimumSalary) {

        return empService.getActiveTopPaidEmployees(minimumSalary);
    }
}


