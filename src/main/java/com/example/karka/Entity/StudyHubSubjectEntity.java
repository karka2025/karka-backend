package com.example.karka.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "studyhub_subject")
public class StudyHubSubjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false,length = 50, name = "subject_name")
    private String subjectname;

    @Column(nullable = false)
    private String imageName;

    @Column(nullable = false)
    private String imageType;

    @Lob
    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    private byte[] imageData;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private StudyHubClassEntity studyHubClass;

    public StudyHubSubjectEntity() {}

    public StudyHubSubjectEntity(String subjectname, String imageName, String imageType, byte[] imageData,
                                 StudyHubClassEntity studyHubClass) {
        this.subjectname = subjectname;
        this.imageName = imageName;
        this.imageType = imageType;
        this.imageData = imageData;
        this.studyHubClass = studyHubClass;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSubjectname() {
		return subjectname;
	}

	public void setSubjectname(String subjectname) {
		this.subjectname = subjectname;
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

    
}

