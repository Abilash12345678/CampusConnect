package com.myproject.model;

import jakarta.persistence.*;

@Entity
	public class Department {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String head;
	    private String building;

	    public Department() {}

	    public Department(Long id, String name, String head, String building) {
	        this.id = id;
	        this.name = name;
	        this.head = head;
	        this.building = building;
	    }

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getHead() { return head; }
	    public void setHead(String head) { this.head = head; }

	    public String getBuilding() { return building; }
	    public void setBuilding(String building) { this.building = building; }

	    @Override
	    public String toString() {
	        return "Department [id=" + id + ", name=" + name + ", head=" + head + ", building=" + building + "]";
	    }
	}


