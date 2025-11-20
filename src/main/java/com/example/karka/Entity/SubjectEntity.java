package com.example.karka.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "subjects")
public class SubjectEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false, length = 100)
	private String icon;

	@Column(nullable = false, length = 100)
	private String name;

	@Column(length = 10)
	private String color;

	
	@ManyToOne
	@JoinColumn(name = "class_id", nullable = false)
	@JsonBackReference
	private ClassEntity classEntity;

	public SubjectEntity() {
	}

	public SubjectEntity(int id, String icon, String name, String color, ClassEntity classEntity) {
		this.id = id;
		this.icon = icon;
		this.name = name;
		this.color = color;
		this.classEntity = classEntity;
	}

	// Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public ClassEntity getClassEntity() {
		return classEntity;
	}

	public void setClassEntity(ClassEntity classEntity) {
		this.classEntity = classEntity;
	}
}
