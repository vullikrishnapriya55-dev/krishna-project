package com.example.deptmgmtsystem.controller;


import com.example.deptmgmtsystem.entity.dept;
import com.example.deptmgmtsystem.service.deptService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/departments")
    @RequiredArgsConstructor
    public class deptController {

        private final deptService deptService;

        // CREATE
        @PostMapping
        public ResponseEntity<dept> addDept(@RequestBody dept dept) {
            return deptService.addDept(dept);
        }

        // GET ALL
        @GetMapping
        public ResponseEntity<List<dept>> getAllDept() {
            return deptService.getAllDept();
        }

        // GET BY ID
        @GetMapping("/{id}")
        public ResponseEntity<dept> getDeptById(@PathVariable Long id) {
            return deptService.getDeptById(id);
        }

        // UPDATE
        @PutMapping("/{id}")
        public ResponseEntity<dept> updateDept(
                @PathVariable Long id,
                @RequestBody dept dept) {

            return deptService.updateDept(id, dept);
        }

        // DELETE
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteDept(@PathVariable Long id) {
            return deptService.deleteDept(id);
        }
    }


