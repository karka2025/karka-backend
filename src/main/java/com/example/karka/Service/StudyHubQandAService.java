package com.example.karka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.karka.Entity.StudyHubLessonEntity;
import com.example.karka.Entity.StudyHubQandAEntity;
import com.example.karka.Repository.StudyHubLessonRepository;
import com.example.karka.Repository.StudyHubQandARepository;

@Service
public class StudyHubQandAService {

    @Autowired
    private StudyHubQandARepository qnaRepo;

    @Autowired
    private StudyHubLessonRepository lessonRepo;

    //add
    public String addQA(int lessonId, String number, String questionText, String fullAnswer, String videoUrl) {

        StudyHubLessonEntity lesson = lessonRepo.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson Not Found with ID: " + lessonId));
        
  
        if (qnaRepo.existsByNumberAndStudyHubLessonId(number, lessonId)) {
            return "This Question Number Already Exists for this Lesson!";
        }

        StudyHubQandAEntity qna = new StudyHubQandAEntity();
        qna.setNumber(number);
        qna.setQuestionText(questionText);
        qna.setFullAnswer(fullAnswer);
        qna.setVideoforquestion(videoUrl);
        qna.setStudyHubLesson(lesson);

        qnaRepo.save(qna);

        return "Q&A Added Successfully";
    }

    //get
    public List<StudyHubQandAEntity> getQAsByLesson(int lessonId) {
        return qnaRepo.findByStudyHubLessonId(lessonId);
    }
    
    //update
    public String updateQA(int qaId, String number, String questionText, String fullAnswer, String videoUrl) {

        StudyHubQandAEntity qna = qnaRepo.findById(qaId)
                .orElseThrow(() -> new RuntimeException("Q&A Not Found with ID: " + qaId));

        qna.setNumber(number);
        qna.setQuestionText(questionText);
        qna.setFullAnswer(fullAnswer);

        if (videoUrl != null && !videoUrl.isBlank()) {
            qna.setVideoforquestion(videoUrl);
        }

        qnaRepo.save(qna);
        return "Q&A Updated Successfully";
    }

    //delete
    public String deleteQA(int qaId) {
        if (!qnaRepo.existsById(qaId)) {
            return "Q&A Not Found";
        }
        qnaRepo.deleteById(qaId);
        return "Q&A Deleted Successfully";
    }

}










