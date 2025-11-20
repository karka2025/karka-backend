package com.example.karka.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "studyhub_lessons")
public class StudyHubLessonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String number; // Example: Unit 1 / Lesson 1

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000,name = "description")
    private String desc;

    @Column(nullable = false)
    private String imageName;

    @Column(nullable = false)
    private String imageType;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] imageData;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private StudyHubClassEntity studyHubClass;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private StudyHubSubjectEntity studyHubSubject;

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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageType() {
		return imageType;
	}

	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

	public byte[] getImageData() {
		return imageData;
	}

	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}

	public StudyHubClassEntity getStudyHubClass() {
		return studyHubClass;
	}

	public void setStudyHubClass(StudyHubClassEntity studyHubClass) {
		this.studyHubClass = studyHubClass;
	}

	public StudyHubSubjectEntity getStudyHubSubject() {
		return studyHubSubject;
	}

	public void setStudyHubSubject(StudyHubSubjectEntity studyHubSubject) {
		this.studyHubSubject = studyHubSubject;
	}

	public StudyHubLessonEntity() {
		
	}

	public StudyHubLessonEntity(int id, String number, String title, String desc, String imageName, String imageType,
			byte[] imageData, StudyHubClassEntity studyHubClass, StudyHubSubjectEntity studyHubSubject) {
		super();
		this.id = id;
		this.number = number;
		this.title = title;
		this.desc = desc;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageData = imageData;
		this.studyHubClass = studyHubClass;
		this.studyHubSubject = studyHubSubject;
	}

	
    
    
}
