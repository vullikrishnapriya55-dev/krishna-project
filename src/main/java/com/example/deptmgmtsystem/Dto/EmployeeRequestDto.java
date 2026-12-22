package com.example.deptmgmtsystem.Dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data

public class EmployeeRequestDto {
    @NotBlank
    private String first_name;
    @NotBlank
    private String last_name;
    @Email
    @NotBlank
    private String Email;
    @Positive
    private Long salary;
    private boolean status;
    private Long dept_id;
}
