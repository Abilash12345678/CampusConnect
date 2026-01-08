package com.myproject.dto;

public class EventDTO {
	 private Long id;
	    private String title;
	    private String description;
	    private String date; // Use String for simplicity (or LocalDate)
	    private String createdBy;
	    
		public EventDTO(Long id, String title, String description, String date, String createdBy) {
			super();
			this.id = id;
			this.title = title;
			this.description = description;
			this.date = date;
			this.createdBy = createdBy;
		}
		public EventDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getDate() {
			return date;
		}
		public void setDate(String date) {
			this.date = date;
		}
		public String getCreatedBy() {
			return createdBy;
		}
		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}
		@Override
		public String toString() {
			return "EventDTO [id=" + id + ", title=" + title + ", description=" + description + ", date=" + date
					+ ", createdBy=" + createdBy + "]";
		}
}
