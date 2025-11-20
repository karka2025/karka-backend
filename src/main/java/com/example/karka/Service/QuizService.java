package com.example.karka.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.karka.Entity.LessonEntity;
import com.example.karka.Entity.QuizEntity;
import com.example.karka.Repository.LessonEntityRepository;
import com.example.karka.Repository.QuizRepository;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepo;

    @Autowired
    LessonEntityRepository lessonRepo;

    //Quiz save add da kanna
    public String addQuiz(int lessonId, QuizEntity quiz) {
    	Optional<LessonEntity> lessons = lessonRepo.findById(lessonId);
        if (lessons.isEmpty()) return "Lesson Not Found";
        LessonEntity lesson = lessons.get();
        quiz.setLessonEntity(lesson);
        quizRepo.save(quiz);
        return "Quiz Added Successfully";
    }

    //Get all Quiz
    public List<QuizEntity> getQuizByLesson(int lessonId) {
        return quizRepo.findByLessonEntity_Id(lessonId);
    }

    //update 
    public String updateQuiz(int quizId, QuizEntity quizData) {

        Optional<QuizEntity> existingQuiz = quizRepo.findById(quizId);
        if(existingQuiz.isEmpty()) {
            return "Quiz not found for ID: " + quizId;
        }

        QuizEntity quiz = existingQuiz.get();
        quiz.setQuestion(quizData.getQuestion());
        quiz.setOptions(quizData.getOptions());
        quiz.setAnswer(quizData.getAnswer());
        
        quizRepo.save(quiz);

        return "Quiz Updated Successfully";
    }
    
    //dlete
    public String deleteQuiz(int quizId) {
        Optional<QuizEntity> quiz = quizRepo.findById(quizId);
        if(quiz.isEmpty()) {
            return "Quiz not found for ID: " + quizId;
        }

        quizRepo.deleteById(quizId);
        return "Quiz Deleted Successfully!";
    }


}
