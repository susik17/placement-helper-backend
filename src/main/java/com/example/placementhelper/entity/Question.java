package com.example.placementhelper.entity;

import lombok.*;
import jakarta.persistence.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Question {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length=2000)
    private String description;
    private String tags;
    private String status; // "pending" or "answered"
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="student_id")
    private User student;
    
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
	public String getTags() {
		return tags;
	}
	public void setTags(String tags) {
		this.tags = tags;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public User getStudent() {
		return student;
	}
	public void setStudent(User student) {
		this.student = student;
	}
	
}
