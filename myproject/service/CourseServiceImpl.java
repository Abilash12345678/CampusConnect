package com.myproject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.CourseDTO;
import com.myproject.model.Course;
import com.myproject.repository.CourseRepository;

@Service
	public class CourseServiceImpl implements CourseService {

	    @Autowired
	    private CourseRepository courseRepository;

	    @Override
	    public Course saveCourse(CourseDTO courseDTO) {
	        Course course = new Course();
	        course.setCourseCode(courseDTO.getCourseCode());
	        course.setName(courseDTO.getName());
	        course.setCredits(courseDTO.getCredits());
	        course.setDescription(courseDTO.getDescription());
	        return courseRepository.save(course);
	    }

	    @Override
	    public List<Course> getAllCourses() {
	        return courseRepository.findAll();
	    }

	    @Override
	    public Course updateCourse(Long id, CourseDTO courseDTO) {
	        Optional<Course> optionalCourse = courseRepository.findById(id);
	        if (optionalCourse.isPresent()) {
	            Course course = optionalCourse.get();
	            course.setCourseCode(courseDTO.getCourseCode());
	            course.setName(courseDTO.getName());
	            course.setCredits(courseDTO.getCredits());
	            course.setDescription(courseDTO.getDescription());
	            return courseRepository.save(course);
	        } else {
	            return null; // Or throw exception
	        }
	    }

	    @Override
	    public boolean deleteCourse(Long id) {
	        Optional<Course> optionalCourse = courseRepository.findById(id);
	        if (optionalCourse.isPresent()) {
	            courseRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}

