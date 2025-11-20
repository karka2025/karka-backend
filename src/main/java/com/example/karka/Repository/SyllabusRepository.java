package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.karka.Entity.SyllabusEntity;

public interface SyllabusRepository extends JpaRepository<SyllabusEntity, Integer> {
    List<SyllabusEntity> findByClassEntityId(int classId);
}
