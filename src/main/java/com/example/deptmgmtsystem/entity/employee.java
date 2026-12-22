package com.example.deptmgmtsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "First name is required")
    private String first_name;
    @NotBlank(message = "Last name is required")
    private String last_name;
    @Email
    @Column(unique=true)
    private String email;
    private Long salary;
    private boolean active;


    @ManyToOne
    @JoinColumn(name="dept_id")
    private dept dept;




}
