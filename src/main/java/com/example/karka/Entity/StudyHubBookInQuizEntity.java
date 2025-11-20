package com.example.karka.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "studyhub_bookin_quiz")
public class StudyHubBookInQuizEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String question;

    private String option1;
    private String option2;
    private String option3;
    private String option4;

    private String answer;

    @ManyToOne
    @JoinColumn(name = "lesson_id")
    private StudyHubLessonEntity studyHubLesson;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getOption1() {
		return option1;
	}

	public void setOption1(String option1) {
		this.option1 = option1;
	}

	public String getOption2() {
		return option2;
	}

	public void setOption2(String option2) {
		this.option2 = option2;
	}

	public String getOption3() {
		return option3;
	}

	public void setOption3(String option3) {
		this.option3 = option3;
	}

	public String getOption4() {
		return option4;
	}

	public void setOption4(String option4) {
		this.option4 = option4;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public StudyHubLessonEntity getStudyHubLesson() {
		return studyHubLesson;
	}

	public void setStudyHubLesson(StudyHubLessonEntity studyHubLesson) {
		this.studyHubLesson = studyHubLesson;
	}

	public StudyHubBookInQuizEntity(int id, String question, String option1, String option2, String option3,
			String option4, String answer, StudyHubLessonEntity studyHubLesson) {
		super();
		this.id = id;
		this.question = question;
		this.option1 = option1;
		this.option2 = option2;
		this.option3 = option3;
		this.option4 = option4;
		this.answer = answer;
		this.studyHubLesson = studyHubLesson;
	}

	public StudyHubBookInQuizEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
