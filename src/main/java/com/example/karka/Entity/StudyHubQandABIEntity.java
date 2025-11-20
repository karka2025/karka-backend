package com.example.karka.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "studyhub_BI")
public class StudyHubQandABIEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;   // Auto increment

    @Column(nullable = false)
    private String number; // Q1, Q2, etc.

    @Column(nullable = false, length = 2000)
    private String questionText;

    @Column(nullable = false, length = 5000)
    private String fullAnswer;

    @Column(nullable = false)
    private String videoforquestion;

    // ✅ Relation → Each Q&A belongs to one Lesson
    @ManyToOne
    @JoinColumn(name = "lesson_id", nullable = false)
    private StudyHubLessonEntity studyHubLesson;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getQuestionText() {
		return questionText;
	}

	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}

	public String getFullAnswer() {
		return fullAnswer;
	}

	public void setFullAnswer(String fullAnswer) {
		this.fullAnswer = fullAnswer;
	}

	public String getVideoforquestion() {
		return videoforquestion;
	}

	public void setVideoforquestion(String videoforquestion) {
		this.videoforquestion = videoforquestion;
	}

	public StudyHubLessonEntity getStudyHubLesson() {
		return studyHubLesson;
	}

	public void setStudyHubLesson(StudyHubLessonEntity studyHubLesson) {
		this.studyHubLesson = studyHubLesson;
	}

	public StudyHubQandABIEntity(int id, String number, String questionText, String fullAnswer, String videoforquestion,
			StudyHubLessonEntity studyHubLesson) {
		super();
		this.id = id;
		this.number = number;
		this.questionText = questionText;
		this.fullAnswer = fullAnswer;
		this.videoforquestion = videoforquestion;
		this.studyHubLesson = studyHubLesson;
	}

	public StudyHubQandABIEntity() {
	
	}
    
    
}


























