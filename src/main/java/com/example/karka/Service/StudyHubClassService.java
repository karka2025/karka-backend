package com.example.karka.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.karka.Entity.StudyHubClassEntity;
import com.example.karka.Repository.StudyHubClassRepositorys;

@Service
public class StudyHubClassService {

	@Autowired
	StudyHubClassRepositorys StudyHubClassRepo;
	
	// add class
	public String addClass(StudyHubClassEntity studyHubClass) {
	    Optional<StudyHubClassEntity> existingClass = StudyHubClassRepo.findByClassname(studyHubClass.getClassname());

	    if (existingClass.isPresent()) {
	        return "Class already exists!";
	    }
	    StudyHubClassRepo.save(studyHubClass);
	    return "Class added successfully";
	}

	// Get all classes
	public List<StudyHubClassEntity> getAllClasses() {
	    return StudyHubClassRepo.findAll();
	}
	
	// Update Class
	public String updateClass(int id, StudyHubClassEntity updatedClass) {

	    Optional<StudyHubClassEntity> existing = StudyHubClassRepo.findById(id);

	    if (existing.isEmpty()) {
	        return "Class Not Found!";
	    }

	    StudyHubClassEntity classData = existing.get();
	    classData.setClassname(updatedClass.getClassname());
	    classData.setIcon(updatedClass.getIcon());
	    classData.setColor(updatedClass.getColor());

	    StudyHubClassRepo.save(classData);

	    return "Class updated successfully";
	}


	// Delete Class
	public String deleteClass(int id) {

	    Optional<StudyHubClassEntity> existing = StudyHubClassRepo.findById(id);

	    if (existing.isEmpty()) {
	        return "Class Not Found!";
	    }

	    StudyHubClassRepo.deleteById(id);
	    return "Class deleted successfully";
	}



}























