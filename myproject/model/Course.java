package com.myproject.model;

import jakarta.persistence.*;

	@Entity
	public class Course {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(unique = true)
	    private String courseCode;

	    private String name;
	    private int credits;
	    private String description;

	    public Course() {}

	    public Course(Long id, String courseCode, String name, int credits, String description) {
	        this.id = id;
	        this.courseCode = courseCode;
	        this.name = name;
	        this.credits = credits;
	        this.description = description;
	    }

	    public Long getId() {
	    	return id; }
	    public void setId(Long id) { 
	    	this.id = id; }

	    public String getCourseCode() { 
	    	return courseCode; }
	    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

	    public String getName() { 
	    	return name; }
	    public void setName(String name) {
	    	this.name = name; }

	    public int getCredits() { 
	    	return credits; }
	    public void setCredits(int credits) { 
	    	this.credits = credits; }

	    public String getDescription() { 
	    	return description; }
	    public void setDescription(String description) {
	    	this.description = description; }

	    @Override
	    public String toString() {
	        return "Course [id=" + id + ", courseCode=" + courseCode + ", name=" + name + ", credits=" + credits + ", description=" + description + "]";
	    }
	}



