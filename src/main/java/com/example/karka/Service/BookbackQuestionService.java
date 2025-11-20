package com.example.karka.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.BookbackQuestionEntity;
import com.example.karka.Entity.LessonEntity;
import com.example.karka.Repository.BookbackQuestionRepositry;
import com.example.karka.Repository.LessonEntityRepository;

@Service
public class BookbackQuestionService {

	@Autowired
	LessonEntityRepository Lessonrepo;

	@Autowired
	BookbackQuestionRepositry BookbackQuestionrepo;

	// add bbquestion and answer
	public String addBBquestions(int lessonId, BookbackQuestionEntity bBquestionadd) {
		Optional<LessonEntity> lessonexting = Lessonrepo.findById(lessonId);
		if (lessonexting.isEmpty()) {
			return "Lesson not found for ID: " + lessonId;
		}
		Optional<BookbackQuestionEntity> questioNum = BookbackQuestionrepo.findByNumber(bBquestionadd.getNumber());
		if (questioNum.isPresent()) {
			return "Question numder alreay There " + bBquestionadd.getNumber();
		}
		LessonEntity lessons = lessonexting.get();
		bBquestionadd.setLessonEntity(lessons);

		BookbackQuestionrepo.save(bBquestionadd);
		return "Bookback Question added successfully for Lesson ID: " + lessonId;
	}

	public List<BookbackQuestionEntity> getBookbackQuestions(int lessonId) {
		Optional<LessonEntity> lessonOpt = Lessonrepo.findById(lessonId);
		if (lessonOpt.isEmpty()) {
			throw new RuntimeException("❌ Lesson not found for ID: " + lessonId);
		}
		return BookbackQuestionrepo.findByLessonEntity_Id(lessonId);
	}

	// update bbquestion and answer da kanna
	public String updateBookbackQuestion(int lessonId, int questionId, BookbackQuestionEntity updatedQuestion) {
		Optional<LessonEntity> lessonOpt = Lessonrepo.findById(lessonId);
		if (lessonOpt.isEmpty()) {
			return "Lesson not found for ID: " + lessonId;
		}

		Optional<BookbackQuestionEntity> questionOpt = BookbackQuestionrepo.findById(questionId);
		if (questionOpt.isEmpty()) {
			return "Question not found for ID: " + questionId;
		}

		BookbackQuestionEntity existingQuestion = questionOpt.get();

		
		if (existingQuestion.getLessonEntity().getId() != lessonId) {
			return "This question doesn’t belong to the given lesson.";
		}

		
		existingQuestion.setNumber(updatedQuestion.getNumber());
		existingQuestion.setLesson(updatedQuestion.getLesson());
		existingQuestion.setQuestionText(updatedQuestion.getQuestionText());
		existingQuestion.setFullAnswer(updatedQuestion.getFullAnswer());
		existingQuestion.setVideoforquestion(updatedQuestion.getVideoforquestion());

		BookbackQuestionrepo.save(existingQuestion);
		return "Question updated successfully (ID: " + questionId + ")";
	}

	//deleteing
	public String deleteBookbackQuestion(int lessonId, int questionId) {
	   
	    Optional<LessonEntity> lessonOpt = Lessonrepo.findById(lessonId);
	    if (lessonOpt.isEmpty()) {
	        return "❌ Lesson not found for ID: " + lessonId;
	    }

	    
	    Optional<BookbackQuestionEntity> questionOpt = BookbackQuestionrepo.findById(questionId);
	    if (questionOpt.isEmpty()) {
	        return " Question not found with ID: " + questionId;
	    }

	   
	    BookbackQuestionEntity question = questionOpt.get();
	    if (question.getLessonEntity().getId() != lessonId) {
	        return "This question doesn’t belong to the given lesson.";
	    }

	    
	    BookbackQuestionrepo.delete(question);
	    return "Question deleted successfully (ID: " + questionId + ")";
	}

	//delete all bbquestions and answers
	public String deleteAllQuestionsByLesson(int lessonId) {
	    Optional<LessonEntity> lessonOpt = Lessonrepo.findById(lessonId);
	    if (lessonOpt.isEmpty()) {
	        return "Lesson not found for ID: " + lessonId;
	    }

	    List<BookbackQuestionEntity> questions = BookbackQuestionrepo.findByLessonEntity_Id(lessonId);
	    if (questions.isEmpty()) {
	        return "No questions found for this lesson.";
	    }

	    BookbackQuestionrepo.deleteAll(questions);
	    return "Deleted all questions for Lesson ID: " + lessonId;
	}



}
