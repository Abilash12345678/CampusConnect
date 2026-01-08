package com.myproject.dto;

public class FacultyDTO {
	private Long id;
    private String name;
    private String department;
    private String subject;
    private String contact;
	public FacultyDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FacultyDTO(Long id, String name, String department, String subject, String contact) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.subject = subject;
		this.contact = contact;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	@Override
	public String toString() {
		return "FacultyDTO [id=" + id + ", name=" + name + ", department=" + department + ", subject=" + subject
				+ ", contact=" + contact + "]";
	}

}
