package com.myproject.service;

import java.util.List;

import com.myproject.dto.DepartmentDTO;
import com.myproject.model.Department;

public interface DepartmentService {
	Department saveDepartment(DepartmentDTO departmentDTO);
    List<Department> getAllDepartments();
    Department updateDepartment(Long id, DepartmentDTO departmentDTO);
    boolean deleteDepartment(Long id);
}
