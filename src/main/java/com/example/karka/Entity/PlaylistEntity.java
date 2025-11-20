package com.example.karka.Entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "playlist")
public class PlaylistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "video_src", nullable = false, columnDefinition = "TEXT")
    private String src; 

    @Column(name = "video_title", nullable = false, length = 200)
    private String title;

  
    @ManyToOne
    @JoinColumn(name = "lesson_id")
    @JsonIgnoreProperties("playlists")
    private LessonEntity lessonEntity;

  
    public PlaylistEntity() {}

    public PlaylistEntity(int id, String src, String title, LessonEntity lessonEntity) {
        this.id = id;
        this.src = src;
        this.title = title;
        this.lessonEntity = lessonEntity;
    }

  
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSrc() { return src; }
    public void setSrc(String src) { this.src = src; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LessonEntity getLessonEntity() { return lessonEntity; }
    public void setLessonEntity(LessonEntity lessonEntity) { this.lessonEntity = lessonEntity; }
}
