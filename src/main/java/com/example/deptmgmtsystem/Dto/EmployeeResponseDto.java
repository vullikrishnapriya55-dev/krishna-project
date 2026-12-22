package com.example.deptmgmtsystem.Dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class EmployeeResponseDto {

    private Long id;
    private String first_name;
    private String last_name;

    private String Email;
    private Long salary;
    private boolean active;
    private String dept_Name;
}
