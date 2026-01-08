package com.myproject.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import com.myproject.dto.StudentDTO;
import com.myproject.model.Student;
import com.myproject.service.StudentService;
import com.myproject.util.ResponseUtil;

@RestController
	@RequestMapping("/api/students")
	public class StudentController {

	    @Autowired
	    private StudentService studentService;

	    @PostMapping("/save")
	    
	    public Map<String, Object> saveStudent(@RequestBody StudentDTO studentDTO) {
	        Student student = studentService.saveStudent(studentDTO);
	        return ResponseUtil.frameResponse("Student saved successfully", HttpStatus.CREATED, student);
	    }

	    @GetMapping("/all")
	    
	    public Map<String, Object> getAllStudents() {
	        List<Student> students = studentService.getAllStudents();
	        return ResponseUtil.frameResponse("All students fetched", HttpStatus.OK, students);
	    }

	    @PutMapping("/update/{id}")
	    
	    public Map<String, Object> updateStudent(@PathVariable Long id, @RequestBody StudentDTO studentDTO) {
	        Student updated = studentService.updateStudent(id, studentDTO);
	        if (updated != null) {
	            return ResponseUtil.frameResponse("Student updated successfully", HttpStatus.OK, updated);
	        } else {
	            return ResponseUtil.frameResponse("Student not found", HttpStatus.NOT_FOUND);
	        }
	    }

	    @DeleteMapping("/delete/{id}")
	   
	    public Map<String, Object> deleteStudent(@PathVariable Long id) {
	        boolean deleted = studentService.deleteStudent(id);
	        if (deleted) {
	            return ResponseUtil.frameResponse("Student deleted successfully", HttpStatus.OK);
	        } else {
	            return ResponseUtil.frameResponse("Student not found", HttpStatus.NOT_FOUND);
	        }
	    }
	}



