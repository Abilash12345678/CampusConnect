package com.myproject.dto;

public class StudentDTO {
	private Long id;
    private String name;
    private String rollNo;
    private String course;
    private String year;
	public StudentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentDTO(Long id, String name, String rollNo, String course, String year) {
		super();
		this.id = id;
		this.name = name;
		this.rollNo = rollNo;
		this.course = course;
		this.year = year;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRollNo() {
		return rollNo;
	}
	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	@Override
	public String toString() {
		return "StudentDTO [id=" + id + ", name=" + name + ", rollNo=" + rollNo + ", course=" + course + ", year="
				+ year + "]";
	}
	

}