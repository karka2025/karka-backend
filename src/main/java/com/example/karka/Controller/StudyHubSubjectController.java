package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.StudyHubSubjectEntity;
import com.example.karka.Repository.StudyHubClassRepositorys;
import com.example.karka.Service.StudyHubSubjectservice;

@RestController
@RequestMapping("studyhub/subject")
public class StudyHubSubjectController {
	
	@Autowired
	StudyHubClassRepositorys StudyHubClassRepo;
	
	@Autowired
	StudyHubSubjectservice subjectService;

	@PostMapping(value = "/add/{classId}")
	public ResponseEntity<String> addSubject(
	        @PathVariable int classId,
	        @RequestParam("subjectname") String subjectname,
	        @RequestParam("image") MultipartFile imageFile) {

	    String message = subjectService.addSubject(classId, subjectname, imageFile);
	    return ResponseEntity.ok(message);
	}
	
	@GetMapping("/get/{classId}")
	public ResponseEntity<List<StudyHubSubjectEntity>> getSubjects(@PathVariable int classId) {
	    List<StudyHubSubjectEntity> subjects = subjectService.getSubjectsByClass(classId);
	    return ResponseEntity.ok(subjects);
	}
	
	@PutMapping("/update/{subjectId}")
	public ResponseEntity<String> updateSubject(
	        @PathVariable int subjectId,
	        @RequestParam("subjectname") String subjectname,
	        @RequestParam(value = "image", required = false) MultipartFile imageFile) {

	    String message = subjectService.updateSubject(subjectId, subjectname, imageFile);
	    return ResponseEntity.ok(message);
	}
	
	@DeleteMapping("/delete/{subjectId}")
	public ResponseEntity<String> deleteSubject(@PathVariable int subjectId) {
	    String message = subjectService.deleteSubject(subjectId);
	    return ResponseEntity.ok(message);
	}


	



}
















