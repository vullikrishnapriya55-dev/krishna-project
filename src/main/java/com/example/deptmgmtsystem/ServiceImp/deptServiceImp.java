package com.example.deptmgmtsystem.ServiceImp;

import com.example.deptmgmtsystem.entity.dept;
import com.example.deptmgmtsystem.repository.deptRepository;
import com.example.deptmgmtsystem.service.deptService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class deptServiceImp implements deptService {

    private final deptRepository deptRepository;

    // CREATE
    @Override
    public ResponseEntity<dept> addDept(dept dept) {


        dept savedDept = deptRepository.save(dept);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedDept);
    }

    // GET ALL
    @Override
    public ResponseEntity<List<dept>> getAllDept() {

        List<dept> deptList = deptRepository.findAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(deptList);
    }

    // GET BY ID
    @Override
    public ResponseEntity<dept> getDeptById(Long id) {

        dept dept = deptRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        return ResponseEntity.status(HttpStatus.OK)
                .body(dept);
    }

    // UPDATE
    @Override
    public ResponseEntity<dept> updateDept(Long id, dept dept) {

        dept existingDept = deptRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        existingDept.setName(dept.getName());
        existingDept.setLocation(dept.getLocation());

        dept updatedDept = deptRepository.save(existingDept);

        return ResponseEntity.status(HttpStatus.OK)
                .body(updatedDept);
    }

    // DELETE
    @Override
    public ResponseEntity<Void> deleteDept(Long id) {

        dept dept = deptRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        deptRepository.delete(dept);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}
