package com.myproject.dto;

public class DepartmentDTO {
	private Long id;
    private String name;
    private String head;
    private String building;
	public DepartmentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DepartmentDTO(Long id, String name, String head, String building) {
		super();
		this.id = id;
		this.name = name;
		this.head = head;
		this.building = building;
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
	public String getHead() {
		return head;
	}
	public void setHead(String head) {
		this.head = head;
	}
	public String getBuilding() {
		return building;
	}
	public void setBuilding(String building) {
		this.building = building;
	}
	@Override
	public String toString() {
		return "DepartmentDTO [id=" + id + ", name=" + name + ", head=" + head + ", building=" + building + "]";
	}

}
