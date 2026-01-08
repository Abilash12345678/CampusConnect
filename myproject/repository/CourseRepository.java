package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myproject.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{

}
