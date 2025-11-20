package com.example.karka.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.StudyHubLessonEntity;
import com.example.karka.Entity.StudyHubQandABIEntity;
import com.example.karka.Repository.StudyHubLessonRepository;
import com.example.karka.Repository.StudyHubQandABIRepository;


@Service
public class StudyHubQandABIService {

	@Autowired
	private StudyHubQandABIRepository StudyHubQandABrepo;

	@Autowired
	private StudyHubLessonRepository lessonRepo;


    public String addQA(int lessonId, StudyHubQandABIEntity qna) {

        StudyHubLessonEntity lesson = lessonRepo.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson Not Found with ID: " + lessonId));
        
        if (StudyHubQandABrepo.existsByNumberAndStudyHubLessonId(qna.getNumber(), lessonId)) {
            return "This Question Number already exists for this lesson!";
        }

        // ✅ Set Lesson before save
        qna.setStudyHubLesson(lesson);

        StudyHubQandABrepo.save(qna);

        return "Q&A Added Successfully";
    }

    //get
    public List<StudyHubQandABIEntity> getQAsByLesson(int lessonId) {
        return StudyHubQandABrepo.findByStudyHubLessonId(lessonId); // ✅ Correct
    }
    
    //update 
    public String updateQA(int qaId, StudyHubQandABIEntity updatedQna) {

        StudyHubQandABIEntity existingQna = StudyHubQandABrepo.findById(qaId)
                .orElseThrow(() -> new RuntimeException("Q&A Not Found with ID: " + qaId));

        // ✅ Update values
        existingQna.setNumber(updatedQna.getNumber());
        existingQna.setQuestionText(updatedQna.getQuestionText());
        existingQna.setFullAnswer(updatedQna.getFullAnswer());

        if (updatedQna.getVideoforquestion() != null && !updatedQna.getVideoforquestion().isBlank()) {
            existingQna.setVideoforquestion(updatedQna.getVideoforquestion());
        }

        StudyHubQandABrepo.save(existingQna);
        return "✅ Q&A Updated Successfully";
    }

    //delete
    public String deleteQA(int qaId) {
        if (!StudyHubQandABrepo.existsById(qaId)) {
            return "Q&A Not Found";
        }
        StudyHubQandABrepo.deleteById(qaId);
        return "Q&A Deleted Successfully";
    }


}







