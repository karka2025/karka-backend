package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.StudyHubBookInQuizEntity;

public interface StudyHubBookInQuizRepository extends JpaRepository<StudyHubBookInQuizEntity, Integer> {
    List<StudyHubBookInQuizEntity> findByStudyHubLessonId(int lessonId);
}
