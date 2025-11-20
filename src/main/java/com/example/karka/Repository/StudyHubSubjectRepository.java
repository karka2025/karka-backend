package com.example.karka.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.StudyHubSubjectEntity;

@Repository
public interface StudyHubSubjectRepository extends JpaRepository<StudyHubSubjectEntity, Integer>{

	List<StudyHubSubjectEntity> findByStudyHubClassId(int classId);
	boolean existsBySubjectnameAndStudyHubClassId(String subjectname, int classId);

}
