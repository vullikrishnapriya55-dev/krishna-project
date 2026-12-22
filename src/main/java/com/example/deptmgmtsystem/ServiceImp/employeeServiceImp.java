
package com.example.deptmgmtsystem.ServiceImp;

import com.example.deptmgmtsystem.Dto.EmployeeResponseDto;
import com.example.deptmgmtsystem.Exception.DuplicateEmailException;
import com.example.deptmgmtsystem.Exception.EmployeeNotFoundException;
import com.example.deptmgmtsystem.entity.dept;
import com.example.deptmgmtsystem.entity.employee;
import com.example.deptmgmtsystem.entity.employee;
import com.example.deptmgmtsystem.repository.deptRepository;
import com.example.deptmgmtsystem.repository.employeeRepository;
import com.example.deptmgmtsystem.service.employeeService;

import com.example.deptmgmtsystem.service.employeeService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class employeeServiceImp implements employeeService {

    private final employeeRepository empRepository;
    private final deptRepository deptRepository;



    // CREATE
    @Override
    public ResponseEntity<employee> addEmployee(employee employee) {

        if (empRepository.existsByEmail(employee.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }


        Long deptId = employee.getDept().getId();

        dept department = deptRepository.findById(deptId)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        employee.setDept(department);

        employee savedEmployee = empRepository.save(employee);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedEmployee);
    }




    // GET ALL
    @Override
    public ResponseEntity<List<employee>> getAllEmp() {

        List<employee> employees = empRepository.findAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(employees);
    }

    // GET BY ID
    @Override
    public ResponseEntity<employee> getEmpById(Long id) {

        employee employee = empRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id: " + id));

        return ResponseEntity.status(HttpStatus.OK)
                .body(employee);
    }

    // UPDATE
    @Override
    public ResponseEntity<employee> UpdateEmpById( employee employee,Long id) {


        employee existingEmployee = empRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found with id: " + id));
        if (!existingEmployee.getEmail().equals(employee.getEmail())
                && empRepository.existsByEmail(employee.getEmail())) {

            throw new DuplicateEmailException("Email already exists");
        }

        existingEmployee.setFirst_name(employee.getFirst_name());
        existingEmployee.setLast_name(employee.getLast_name());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setActive(employee.isActive());
        existingEmployee.setDept(employee.getDept());

        employee updatedEmployee = empRepository.save(existingEmployee);

        return ResponseEntity.status(HttpStatus.OK)
                .body(updatedEmployee);
    }

    // DELETE
    @Override
    public ResponseEntity<Void> deleteEmpById(Long id) {

        employee employee = empRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));

        empRepository.delete(employee);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    public ResponseEntity<List<EmployeeResponseDto>>
    getEmployeesByDepartment(Long departmentId) {

        List<employee> employees =
                empRepository.findByDept_Id(departmentId);

        List<EmployeeResponseDto> responseList = new ArrayList<>();

        for (employee emp : employees) {

            EmployeeResponseDto response = new EmployeeResponseDto();

            response.setId(emp.getId());
            response.setFirst_name(emp.getFirst_name());
            response.setLast_name(emp.getLast_name());
            response.setEmail(emp.getEmail());
            response.setSalary(emp.getSalary());
            response.setActive(emp.isActive());
            response.setDept_Name(emp.getDept().getName());

            responseList.add(response);
        }

        return ResponseEntity.status(HttpStatus.OK).body(responseList);
    }

    @Override
    public ResponseEntity<List<EmployeeResponseDto>>
    getActiveTopPaidEmployees(Long minimumSalary) {

        List<employee> employees =
                empRepository.findByActiveTrueAndSalaryGreaterThanEqualOrderBySalaryDesc(minimumSalary);

        List<EmployeeResponseDto> responseList = new ArrayList<>();

        for (employee emp : employees) {

            EmployeeResponseDto response = new EmployeeResponseDto();

            response.setId(emp.getId());
            response.setFirst_name(emp.getFirst_name());
            response.setLast_name(emp.getLast_name());
            response.setEmail(emp.getEmail());
            response.setSalary(emp.getSalary());
            response.setActive(emp.isActive());

            responseList.add(response);
        }

        return ResponseEntity.status(HttpStatus.OK).body(responseList);
    }
}

