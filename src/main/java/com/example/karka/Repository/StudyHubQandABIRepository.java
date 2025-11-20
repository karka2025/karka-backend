package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.StudyHubQandABIEntity;


public interface StudyHubQandABIRepository extends JpaRepository<StudyHubQandABIEntity, Integer> {
    List<StudyHubQandABIEntity> findByStudyHubLessonId(int lessonId);
    boolean existsByNumber(String number);
	boolean existsByNumberAndStudyHubLessonId(String number, int lessonId);
}

