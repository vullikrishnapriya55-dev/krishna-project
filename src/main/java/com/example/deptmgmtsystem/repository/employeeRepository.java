package com.example.deptmgmtsystem.repository;

import com.example.deptmgmtsystem.entity.employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface employeeRepository extends JpaRepository<employee,Long> {
    boolean existsByEmail(String email);
    List<employee>  findByDept_Id(Long departmentId);
    List<employee> findByActiveTrueAndSalaryGreaterThanEqualOrderBySalaryDesc(Long minimumSalary);
}
