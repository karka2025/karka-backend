package com.example.karka.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookback_questions")
public class BookbackQuestionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "question_number", nullable = false, length = 50)
    private String number;

    @Column(name = "lesson_name", nullable = false, length = 100)
    private String lesson;

    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;

    @Column(name = "full_answer", nullable = false, columnDefinition = "TEXT")
    private String fullAnswer;

    @Column(name = "video_for_question", columnDefinition = "TEXT")
    private String videoforquestion;

    // Many questions belong to one lesson
    @ManyToOne
    @JoinColumn(name = "lesson_id")
    private LessonEntity lessonEntity;

    // Constructors
    public BookbackQuestionEntity() {}

    public BookbackQuestionEntity(int id, String number, String lesson, String questionText,
                                  String fullAnswer, String videoforquestion, LessonEntity lessonEntity) {
        this.id = id;
        this.number = number;
        this.lesson = lesson;
        this.questionText = questionText;
        this.fullAnswer = fullAnswer;
        this.videoforquestion = videoforquestion;
        this.lessonEntity = lessonEntity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getLesson() { return lesson; }
    public void setLesson(String lesson) { this.lesson = lesson; }

    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }

    public String getFullAnswer() { return fullAnswer; }
    public void setFullAnswer(String fullAnswer) { this.fullAnswer = fullAnswer; }

    public String getVideoforquestion() { return videoforquestion; }
    public void setVideoforquestion(String videoforquestion) { this.videoforquestion = videoforquestion; }

    public LessonEntity getLessonEntity() { return lessonEntity; }
    public void setLessonEntity(LessonEntity lessonEntity) { this.lessonEntity = lessonEntity; }
}
