package com.example.deptmgmtsystem.service;

import com.example.deptmgmtsystem.entity.dept;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface deptService {




        ResponseEntity<dept> addDept(dept dept);

        ResponseEntity<List<dept>> getAllDept();

        ResponseEntity<dept> getDeptById(Long id);

        ResponseEntity<dept> updateDept(Long id, dept dept);

        ResponseEntity<Void> deleteDept(Long id);
    }



