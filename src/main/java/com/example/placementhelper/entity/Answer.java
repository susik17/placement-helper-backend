package com.example.placementhelper.entity;

import lombok.*;
import jakarta.persistence.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Answer {
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(length=2000)
    private String content;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="question_id")
    private Question question;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="senior_id")
    private User senior;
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
	public Question getQuestion() {
		return question;
	}
	public void setQuestion(Question question) {
		this.question = question;
	}
	public User getSenior() {
		return senior;
	}
	public void setSenior(User senior) {
		this.senior = senior;
	}
	
}
