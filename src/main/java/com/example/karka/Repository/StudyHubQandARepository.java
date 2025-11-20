package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.StudyHubQandAEntity;

public interface StudyHubQandARepository extends JpaRepository<StudyHubQandAEntity, Integer> {
    List<StudyHubQandAEntity> findByStudyHubLessonId(int lessonId);
    boolean existsByNumberAndStudyHubLessonId(String number, int lessonId);
}
