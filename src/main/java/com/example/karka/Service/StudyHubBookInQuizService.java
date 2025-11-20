package com.example.karka.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.StudyHubBookInQuizEntity;
import com.example.karka.Entity.StudyHubLessonEntity;
import com.example.karka.Repository.StudyHubLessonRepository;
import com.example.karka.Repository.StudyHubBookInQuizRepository;

@Service
public class StudyHubBookInQuizService {

    @Autowired
    private StudyHubBookInQuizRepository quizRepo;

    @Autowired
    private StudyHubLessonRepository lessonRepo;

    public String addQuiz(int lessonId, StudyHubBookInQuizEntity quiz) {

        StudyHubLessonEntity lesson = lessonRepo.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson Not Found with ID: " + lessonId));

        // ✅ Verification to avoid blank options
        if(quiz.getOption1() == null || quiz.getOption2() == null || quiz.getOption3() == null || quiz.getOption4() == null){
            return "❌ All options must be filled!";
        }

        quiz.setStudyHubLesson(lesson);
        quizRepo.save(quiz);

        return "✅ Quiz Question Added Successfully";
    }


    public List<StudyHubBookInQuizEntity> getQuiz(int lessonId) {
        return quizRepo.findByStudyHubLessonId(lessonId);
    }

    public String deleteQuiz(int id) {
        quizRepo.deleteById(id);
        return "Quiz Deleted Successfully";
    }

    public String updateQuiz(int id, StudyHubBookInQuizEntity updatedQuiz) {
        StudyHubBookInQuizEntity quiz = quizRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz Not Found"));

        quiz.setQuestion(updatedQuiz.getQuestion());
        quiz.setOption1(updatedQuiz.getOption1());
        quiz.setOption2(updatedQuiz.getOption2());
        quiz.setOption3(updatedQuiz.getOption3());
        quiz.setOption4(updatedQuiz.getOption4());
        quiz.setAnswer(updatedQuiz.getAnswer());

        quizRepo.save(quiz);

        return "Quiz Updated Successfully";
    }
}
