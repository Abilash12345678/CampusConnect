package com.myproject.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.myproject.dto.CourseDTO;
import com.myproject.model.Course;
import com.myproject.service.CourseService;
import com.myproject.util.ResponseUtil;

@RestController
	@RequestMapping("/api/courses")

	public class CourseController {

	    @Autowired
	    private CourseService courseService;

	    @PostMapping("/save")
	    public Map<String, Object> saveCourse(@RequestBody CourseDTO courseDTO) {
	        Course course = courseService.saveCourse(courseDTO);
	        return ResponseUtil.frameResponse("Course saved successfully", HttpStatus.CREATED, course);
	    }

	    @GetMapping("/all")
	    public Map<String, Object> getAllCourses() {
	        List<Course> courses = courseService.getAllCourses();
	        return ResponseUtil.frameResponse("All courses fetched", HttpStatus.OK, courses);
	    }

	    @PutMapping("/update/{id}")
	    public Map<String, Object> updateCourse(@PathVariable Long id, @RequestBody CourseDTO courseDTO) {
	        Course updated = courseService.updateCourse(id, courseDTO);
	        if (updated != null) {
	            return ResponseUtil.frameResponse("Course updated successfully", HttpStatus.OK, updated);
	        } else {
	            return ResponseUtil.frameResponse("Course not found", HttpStatus.NOT_FOUND);
	        }
	    }

	    @DeleteMapping("/delete/{id}")
	    public Map<String, Object> deleteCourse(@PathVariable Long id) {
	        boolean deleted = courseService.deleteCourse(id);
	        if (deleted) {
	            return ResponseUtil.frameResponse("Course deleted successfully", HttpStatus.OK);
	        } else {
	            return ResponseUtil.frameResponse("Course not found", HttpStatus.NOT_FOUND);
	        }
	    }
	}

