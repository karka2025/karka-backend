package com.example.karka.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.ClassEntity;
import com.example.karka.Entity.SubjectEntity;
import com.example.karka.Repository.ClassRepository;
import com.example.karka.Repository.Subjectrepository;

@Service
public class Subjectservice {

	@Autowired
	ClassRepository classrepo;

	@Autowired
	Subjectrepository subjectRepo;

	// add subjects
	public String addsub(int id, SubjectEntity subjectentity) {

		Optional<ClassEntity> existingClass = classrepo.findById(id);
		if (existingClass.isEmpty()) {
			return "Class not found";
		}

		ClassEntity classes = existingClass.get();
		
		subjectentity.setClassEntity(classes);
		subjectRepo.save(subjectentity);
		
		 return "Subject added successfully";
	}

	// getall subjects kannan😆😆😆 is i am the creater 🫵🫵🫵🫵🫵
	public List<SubjectEntity> findByClassId(int classId) {
		Optional<ClassEntity> extiting = classrepo.findById(classId);
		if (extiting.isPresent()) {
			return subjectRepo.findByClassEntityId(classId);
		}
		throw new RuntimeException("Class is not found: " + classId);
	}

	//subject Delete
	public String deletesub(int id) {
		Optional<SubjectEntity> extiting = subjectRepo.findById(id);
		if (extiting.isPresent()) {
			subjectRepo.deleteById(id);
			return "Subjects was deleted";
		}
		return "Subject not Found";
	}

	//// Update fields
	public String updateSub(int id, SubjectEntity subjectentity) {
	    Optional<SubjectEntity> existingSub = subjectRepo.findById(id);
	    if (existingSub.isEmpty()) {
	        return "Subject not found";
	    }

	    SubjectEntity subToUpdate = existingSub.get();

	    // Update fields
	    subToUpdate.setName(subjectentity.getName());
	    subToUpdate.setIcon(subjectentity.getIcon());
	    subToUpdate.setColor(subjectentity.getColor());

	    subjectRepo.save(subToUpdate);
	    return "Subject updated successfully";
	}


}
