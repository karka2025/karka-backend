package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.LessonEntity;

@Repository
public interface LessonEntityRepository extends JpaRepository<LessonEntity, Integer> {
    List<LessonEntity> findByClassentity_IdAndSubjectentity_Id(int classId, int subId);
}

