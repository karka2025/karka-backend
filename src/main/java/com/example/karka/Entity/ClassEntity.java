package com.example.karka.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "classes")
public class ClassEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "class_icon", nullable = false, length = 100)
	private String classIcon;

	@Column(name = "class_name", nullable = false, length = 50)
	private String className;

	@Column(name = "class_level", nullable = false, length = 100)
	private String classLevel;

	@Column(name = "bg_color", length = 10)
	private String bgColor;

	@Column(name = "icon_color", length = 10)
	private String iconColor;

	@OneToMany(mappedBy = "classEntity", fetch = FetchType.EAGER) // Fetch subjects automatically
	@JsonManagedReference
	private List<SubjectEntity> subjects;

	@OneToMany(mappedBy = "classEntity", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<BookEntity> books;

	public ClassEntity() {
	}

	public ClassEntity(int id, String classIcon, String className, String classLevel, String bgColor,
			String iconColor) {
		this.id = id;
		this.classIcon = classIcon;
		this.className = className;
		this.classLevel = classLevel;
		this.bgColor = bgColor;
		this.iconColor = iconColor;
	}

	// Getters and Setters

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getClassIcon() {
		return classIcon;
	}

	public void setClassIcon(String classIcon) {
		this.classIcon = classIcon;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getClassLevel() {
		return classLevel;
	}

	public void setClassLevel(String classLevel) {
		this.classLevel = classLevel;
	}

	public String getBgColor() {
		return bgColor;
	}

	public void setBgColor(String bgColor) {
		this.bgColor = bgColor;
	}

	public String getIconColor() {
		return iconColor;
	}

	public void setIconColor(String iconColor) {
		this.iconColor = iconColor;
	}
}
