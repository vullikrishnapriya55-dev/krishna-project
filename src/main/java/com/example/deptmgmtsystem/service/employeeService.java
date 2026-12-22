package com.example.deptmgmtsystem.service;

import com.example.deptmgmtsystem.Dto.EmployeeResponseDto;
import com.example.deptmgmtsystem.entity.employee;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface employeeService {




        ResponseEntity<employee> addEmployee(employee employee);

        ResponseEntity<List<employee>> getAllEmp();

        ResponseEntity<employee> getEmpById(Long id);

        ResponseEntity<employee> UpdateEmpById(employee employee,Long id);

        ResponseEntity<Void> deleteEmpById(Long id);

        ResponseEntity<List<EmployeeResponseDto>>
        getEmployeesByDepartment(Long dept_Id);

        ResponseEntity<List<EmployeeResponseDto>>
        getActiveTopPaidEmployees(Long minimumSalary);
    }
