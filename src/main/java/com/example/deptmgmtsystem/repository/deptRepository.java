package com.example.deptmgmtsystem.repository;


import com.example.deptmgmtsystem.entity.dept;
import com.example.deptmgmtsystem.entity.employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface deptRepository extends JpaRepository<dept,Long> {
}
