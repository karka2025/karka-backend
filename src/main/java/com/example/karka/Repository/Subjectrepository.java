package com.example.karka.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.karka.Entity.SubjectEntity;

@Repository
public interface Subjectrepository extends JpaRepository<SubjectEntity, Integer>{

	List<SubjectEntity> findByClassEntityId(int classId);
	
	Optional<SubjectEntity> findByName(String name);

}
