package com.example.karka.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.StudyHubLessonEntity;

public interface StudyHubLessonRepository extends JpaRepository<StudyHubLessonEntity, Integer> {
    List<StudyHubLessonEntity> findByStudyHubClassIdAndStudyHubSubjectId(int classId, int subjectId);

	Optional<StudyHubLessonEntity> findByTitle(String title);
	Optional<StudyHubLessonEntity> findByTitleAndStudyHubClassIdAndStudyHubSubjectId(
            String title, int classId, int subId);
  
}
