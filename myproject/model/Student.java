package com.myproject.model;

import jakarta.persistence.*;
@Entity
public class Student {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String rollNo;

    private String course;

    private String year;

    public Student() {}

    public Student(Long id, String name, String rollNo, String course, String year) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
        this.year = year;
    }

    public Long getId() { 
    	return id; }
    public void setId(Long id) { 
    	this.id = id; }

    public String getName() {
    	return name; }
    public void setName(String name) { 
    	this.name = name; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { 
    	this.rollNo = rollNo;
    	}

    public String getCourse() { 
    	return course; }
    public void setCourse(String course) { 
    	this.course = course; }

    public String getYear() { 
    	return year; }
    public void setYear(String year) { 
    	this.year = year; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", rollNo=" + rollNo + ", course=" + course + ", year=" + year + "]";
    }
}





   
