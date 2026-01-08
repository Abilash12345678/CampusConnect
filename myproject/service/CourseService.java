package com.myproject.service;

import java.util.List;

import com.myproject.dto.CourseDTO;
import com.myproject.model.Course;

public interface CourseService {
	Course saveCourse(CourseDTO courseDTO);
    List<Course> getAllCourses();
    Course updateCourse(Long id, CourseDTO courseDTO);
    boolean deleteCourse(Long id);
}
