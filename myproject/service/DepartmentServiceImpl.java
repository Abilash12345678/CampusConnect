package com.myproject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.DepartmentDTO;
import com.myproject.model.Department;
import com.myproject.repository.DepartmentRepository;

@Service
	public class DepartmentServiceImpl implements DepartmentService {

	    @Autowired
	    private DepartmentRepository departmentRepository;

	    @Override
	    public Department saveDepartment(DepartmentDTO departmentDTO) {
	        Department dept = new Department();
	        dept.setName(departmentDTO.getName());
	        dept.setHead(departmentDTO.getHead());
	        dept.setBuilding(departmentDTO.getBuilding());
	        return departmentRepository.save(dept);
	    }

	    @Override
	    public List<Department> getAllDepartments() {
	        return departmentRepository.findAll();
	    }

	    @Override
	    public Department updateDepartment(Long id, DepartmentDTO departmentDTO) {
	        Optional<Department> optionalDepartment = departmentRepository.findById(id);
	        if (optionalDepartment.isPresent()) {
	            Department dept = optionalDepartment.get();
	            dept.setName(departmentDTO.getName());
	            dept.setHead(departmentDTO.getHead());
	            dept.setBuilding(departmentDTO.getBuilding());
	            return departmentRepository.save(dept);
	        } else {
	            return null;
	        }
	    }

	    @Override
	    public boolean deleteDepartment(Long id) {
	        Optional<Department> optionalDepartment = departmentRepository.findById(id);
	        if (optionalDepartment.isPresent()) {
	            departmentRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}


