package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.karka.Entity.StudyHubClassEntity;
import com.example.karka.Service.StudyHubClassService;

@RestController
@RequestMapping("studyhub")
public class StudyHubClassController {
	
	@Autowired
	StudyHubClassService studyhunservice;
	
	//stugyhub add class
	  @PostMapping("/add")
	    public ResponseEntity<String> addClass(@RequestBody StudyHubClassEntity studyHubClass) {
		  String message = studyhunservice.addClass(studyHubClass);
		  return ResponseEntity.ok(message);
	    }
	  
	// Get all class list
	  @GetMapping("/get")
	  public ResponseEntity<List<StudyHubClassEntity>> getAllClasses() {
	      List<StudyHubClassEntity> classList = studyhunservice.getAllClasses();
	      return ResponseEntity.ok(classList);
	  }
	  
	// UPDATE class
	  @PutMapping("/update/{id}")
	  public ResponseEntity<String> updateClass(@PathVariable int id, @RequestBody StudyHubClassEntity studyHubClass) {
	      String message = studyhunservice.updateClass(id, studyHubClass);
	      return ResponseEntity.ok(message);
	  }


	  // DELETE class
	  @DeleteMapping("/delete/{id}")
	  public ResponseEntity<String> deleteClass(@PathVariable int id) {
	      String message = studyhunservice.deleteClass(id);
	      return ResponseEntity.ok(message);
	  }



}



















