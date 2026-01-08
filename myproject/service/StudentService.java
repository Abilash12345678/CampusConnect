package com.myproject.service;

import java.util.List;

import com.myproject.dto.StudentDTO;
import com.myproject.model.Student;

public interface StudentService {
	Student saveStudent(StudentDTO studentDTO);
    List<Student> getAllStudents();
    Student updateStudent(Long id, StudentDTO studentDTO);
    boolean deleteStudent(Long id);

}
