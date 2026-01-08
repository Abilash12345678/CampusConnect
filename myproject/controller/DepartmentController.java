package com.myproject.controller;

import java.util.*;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.myproject.dto.DepartmentDTO;
import com.myproject.model.Department;
import com.myproject.service.DepartmentService;
import com.myproject.util.ResponseUtil;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/save")
    public Map<String, Object> saveDepartment(@RequestBody DepartmentDTO departmentDTO) {
        Department dept = departmentService.saveDepartment(departmentDTO);
        return ResponseUtil.frameResponse("Department saved successfully", HttpStatus.CREATED, dept);
    }

    @GetMapping("/all")
    public Map<String, Object> getAllDepartments() {
        List<Department> departments = departmentService.getAllDepartments();
        return ResponseUtil.frameResponse("All departments fetched", HttpStatus.OK, departments);
    }

    @PutMapping("/update/{id}")
    public Map<String, Object> updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO) {
        Department updated = departmentService.updateDepartment(id, departmentDTO);
        if (updated != null) {
            return ResponseUtil.frameResponse("Department updated successfully", HttpStatus.OK, updated);
        } else {
            return ResponseUtil.frameResponse("Department not found", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteDepartment(@PathVariable Long id) {
        boolean deleted = departmentService.deleteDepartment(id);
        if (deleted) {
            return ResponseUtil.frameResponse("Department deleted successfully", HttpStatus.OK);
        } else {
            return ResponseUtil.frameResponse("Department not found", HttpStatus.NOT_FOUND);
        }
    }
}