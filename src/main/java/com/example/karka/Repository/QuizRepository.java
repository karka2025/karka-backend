package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.QuizEntity;

public interface QuizRepository extends JpaRepository<QuizEntity, Integer> {
    List<QuizEntity> findByLessonEntity_Id(int lessonId);
}