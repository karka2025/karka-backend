package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.karka.Entity.SubjectEntity;
import com.example.karka.Repository.Subjectrepository;
import com.example.karka.Service.Subjectservice;

@RestController
@RequestMapping("Subject")
public class SubjectController {

	@Autowired
	Subjectservice subservice;
	
	@Autowired
	Subjectrepository subjectRepo;

	@PostMapping("/add/{id}")
	ResponseEntity<String> addSubject(@PathVariable int id, @RequestBody SubjectEntity subjectentity) {
		String messeage = subservice.addsub(id, subjectentity);
		return ResponseEntity.ok(messeage);
	}

	@GetMapping("/all/{classId}")
	public ResponseEntity<List<SubjectEntity>> getSubjectsByClass(@PathVariable int classId) {
		List<SubjectEntity> subjects = subservice.findByClassId(classId);
		return ResponseEntity.ok(subjects);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> detetedsub(@PathVariable int id) {
		String subjects = subservice.deletesub(id);
		return ResponseEntity.ok(subjects);
		
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateSubject(@PathVariable int id, @RequestBody SubjectEntity subjectentity) {
	    String message = subservice.updateSub(id, subjectentity);
	    return ResponseEntity.ok(message);
	}

	@GetMapping("/getSubjectCount")
	public ResponseEntity<Long> getSubjectcount(){
		long subcount = subjectRepo.count();
		return ResponseEntity.ok(subcount);
	}
	
	


}
