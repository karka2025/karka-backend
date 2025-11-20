package com.example.karka.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Lesson")
public class LessonEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "Lesson_title", nullable = false, length = 50)
	private String title;
	@Column(name = "Lesson_desc", nullable = false, length = 200)
	private String desc;
	@Column(name = "Lesson_color", nullable = false, length = 50)
	private String color;

	@Column(name = "Lesson_image_name")
	private String imageName;

	@Column(name = "Lesson_image_type")
	private String imageType;

	@Lob
	@Column(name = "Lesson_image_data", columnDefinition = "LONGBLOB")
	private byte[] imageData;

	@ManyToOne
	@JoinColumn(name = "class_id")
	private ClassEntity classentity;

	@ManyToOne
	@JoinColumn(name = "subject_id")
	private SubjectEntity subjectentity;
	
	//kanna Aurodelete forBookbackQuestionandanswer
	@OneToMany(mappedBy = "lessonEntity", cascade = CascadeType.ALL,orphanRemoval = true)
	private List<BookbackQuestionEntity> bookbackQuestions = new ArrayList<>();

	public LessonEntity() {

	}

	public LessonEntity(int id, int number, String title, String desc, String color, String imageName, String imageType,
			byte[] imageData, ClassEntity classentity, SubjectEntity subjectentity) {
		super();
		this.id = id;

		this.title = title;
		this.desc = desc;
		this.color = color;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageData = imageData;
		this.classentity = classentity;
		this.subjectentity = subjectentity;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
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

	public ClassEntity getClassentity() {
		return classentity;
	}

	public void setClassentity(ClassEntity classentity) {
		this.classentity = classentity;
	}

	public SubjectEntity getSubjectentity() {
		return subjectentity;
	}

	public void setSubjectentity(SubjectEntity subjectentity) {
		this.subjectentity = subjectentity;
	}

}
