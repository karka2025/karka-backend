package com.example.karka.Entity;

import jakarta.persistence.Column; 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Comments {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;

	private String username;
	@Column(columnDefinition = "TEXT")
	private String usertext;
	
	@ManyToOne
	@JoinColumn(name = "lesson_id")
	private StudyHubLessonEntity lesson;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUsertext() {
		return usertext;
	}

	public void setUsertext(String usertext) {
		this.usertext = usertext;
	}

	public StudyHubLessonEntity getLesson() {
		return lesson;
	}

	public void setLesson(StudyHubLessonEntity lesson) {
		this.lesson = lesson;
	}

	public Comments(int id, String username, String usertext, StudyHubLessonEntity lesson) {
		super();
		this.id = id;
		this.username = username;
		this.usertext = usertext;
		this.lesson = lesson;
	}

	public Comments() {
		
	}

	
	

	


}
