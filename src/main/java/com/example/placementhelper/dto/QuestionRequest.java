package com.example.placementhelper.dto;


import lombok.Data;

@Data
public class QuestionRequest {
	 private String title;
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
		private String description;
	    private String tags;
}
