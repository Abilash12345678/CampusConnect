package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myproject.model.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
