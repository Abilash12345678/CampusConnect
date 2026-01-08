package com.myproject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.StudentDTO;
import com.myproject.model.Student;
import com.myproject.repository.StudentRepository;
@Service
public class StudentServiceImpl implements StudentService{
	 @Autowired
	    private StudentRepository studentRepository;

	    @Override
	    public Student saveStudent(StudentDTO studentDTO) {
	        Student student = new Student();
	        student.setName(studentDTO.getName());
	        student.setRollNo(studentDTO.getRollNo());
	        student.setCourse(studentDTO.getCourse());
	        student.setYear(studentDTO.getYear());
	        return studentRepository.save(student);
	    }

	    @Override
	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    @Override
	    public Student updateStudent(Long id, StudentDTO studentDTO) {
	        Optional<Student> optionalStudent = studentRepository.findById(id);
	        if (optionalStudent.isPresent()) {
	            Student student = optionalStudent.get();
	            student.setName(studentDTO.getName());
	            student.setRollNo(studentDTO.getRollNo());
	            student.setCourse(studentDTO.getCourse());
	            student.setYear(studentDTO.getYear());
	            return studentRepository.save(student);
	        } else {
	            return null; // Or throw exception
	        }
	    }

	    @Override
	    public boolean deleteStudent(Long id) {
	        Optional<Student> optionalStudent = studentRepository.findById(id);
	        if (optionalStudent.isPresent()) {
	            studentRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}


