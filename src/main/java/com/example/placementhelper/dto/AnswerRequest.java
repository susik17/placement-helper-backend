package com.example.placementhelper.dto;

import lombok.Data;

@Data
public class AnswerRequest {
	private String content;
	

    public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

}
