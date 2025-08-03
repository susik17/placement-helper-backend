package com.example.placementhelper.dto;

import lombok.Data;

@Data
public class AnswerDto {
    private Long id;
    private String content;
    private QuestionDto question;
    private UserDto senior;
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public QuestionDto getQuestion() {
		return question;
	}
	public void setQuestion(QuestionDto question) {
		this.question = question;
	}
	public UserDto getSenior() {
		return senior;
	}
	public void setSenior(UserDto senior) {
		this.senior = senior;
	}
	
}
