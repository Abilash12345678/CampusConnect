package com.myproject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
	public class Event {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String title;
	    private String description;
	    private String date; // Could be LocalDate or String
	    private String createdBy;

	    public Event() {}

	    public Event(Long id, String title, String description, String date, String createdBy) {
	        this.id = id;
	        this.title = title;
	        this.description = description;
	        this.date = date;
	        this.createdBy = createdBy;
	    }

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getTitle() { return title; }
	    public void setTitle(String title) { this.title = title; }

	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }

	    public String getDate() { return date; }
	    public void setDate(String date) { this.date = date; }

	    public String getCreatedBy() { return createdBy; }
	    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

	    @Override
	    public String toString() {
	        return "Event [id=" + id + ", title=" + title + ", description=" + description + ", date=" + date + ", createdBy=" + createdBy + "]";
	    }
	}
