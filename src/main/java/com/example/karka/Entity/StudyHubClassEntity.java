package com.example.karka.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "studyhub_class")
public class StudyHubClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "class_name", nullable = false)
    private String classname;

    @Column(nullable = false)
    private String icon;

    @Column(nullable = false)
    private String color;
    

    // Default Constructor
    public StudyHubClassEntity() {}

    // Parameter Constructor
    public StudyHubClassEntity(String classname, String icon, String color) {
        this.classname = classname;
        this.icon = icon;
        this.color = color;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClassname() {
        return classname;
    }

    public void setClassname(String classname) {
        this.classname = classname;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

