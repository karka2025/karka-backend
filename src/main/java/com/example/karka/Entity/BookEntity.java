package com.example.karka.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name = "Books")
public class BookEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String title;
	private String color;
	private String imageName;
	private String imageType;

	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] imageData;

	private String fileName;
	
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] pdfData;


	// ⭐ Proper JPA relation
	@ManyToOne
	@JoinColumn(name = "class_id")
	@JsonBackReference
	private ClassEntity classEntity;
	
	public byte[] getPdfData() {
	    return pdfData;
	}

	public void setPdfData(byte[] pdfData) {
	    this.pdfData = pdfData;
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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public ClassEntity getClassEntity() {
		return classEntity;
	}

	public void setClassEntity(ClassEntity classEntity) {
		this.classEntity = classEntity;
	}

	public BookEntity(int id, String title, String color, String imageName, String imageType, byte[] imageData,
			String fileName, ClassEntity classEntity) {
		super();
		this.id = id;
		this.title = title;
		this.color = color;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageData = imageData;
		this.fileName = fileName;
		this.classEntity = classEntity;
	}

	public BookEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

}
