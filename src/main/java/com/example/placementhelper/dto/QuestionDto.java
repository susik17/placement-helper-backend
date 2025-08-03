package com.example.placementhelper.dto;

import lombok.Data;

@Data
public class QuestionDto {
    private Long id;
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
	public UserDto getStudent() {
		return student;
	}
	public void setStudent(UserDto student) {
		this.student = student;
	}
	public Boolean getMine() {
		return mine;
	}
	public void setMine(Boolean mine) {
		this.mine = mine;
	}
	private String title;
    private String description;
    private String tags;
    private String status;
    private UserDto student;
    private Boolean mine;
}
