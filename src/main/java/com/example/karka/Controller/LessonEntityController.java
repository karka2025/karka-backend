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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.LessonEntity;
import com.example.karka.Repository.LessonEntityRepository;
import com.example.karka.Repository.Subjectrepository;
import com.example.karka.Service.LessonEntityService;

@RestController
@RequestMapping("lesson")
public class LessonEntityController {

	@Autowired
	LessonEntityRepository lessonRepo;

	@Autowired
	LessonEntityService Lessonser;
	
	@Autowired
	Subjectrepository subjectRepo;

	// save lessons
	@PostMapping(value = "add/{classId}/{subId}")
	public ResponseEntity<String> addLessonWithImage(
	        @PathVariable int classId,
	        @PathVariable int subId,
	        @RequestParam("title") String title,
	        @RequestParam("desc") String desc,
	        @RequestParam("color") String color,
	        @RequestParam(value = "file", required = false) MultipartFile file) {


	        String message = Lessonser.addLessonWithImage(classId, subId, title, desc, color, file);
	        return ResponseEntity.ok(message);
	}


	// getlessons
	@GetMapping("get/{classId}/{subId}")
	public ResponseEntity<List<LessonEntity>> geytlessons(@PathVariable int classId, @PathVariable int subId) {
		List<LessonEntity> lessons = Lessonser.getalllessons(classId, subId);
		return ResponseEntity.ok(lessons);

	}
	
	//delete
	@DeleteMapping("del/{classId}/{subId}/{lessonId}")
	public ResponseEntity<String> dellessons(@PathVariable int classId, @PathVariable int subId,@PathVariable int lessonId) {
		String lessons = Lessonser.deleteessons(classId, subId,lessonId);
		return ResponseEntity.ok(lessons);

	}
	
	//update
	@PutMapping("update/{classId}/{subId}/{lessonId}")
	public ResponseEntity<String> updatelessons(@PathVariable int classId, @PathVariable int subId,@PathVariable int lessonId,@RequestBody LessonEntity lessonentity) {
		String lessons = Lessonser.updateLesson(classId, subId,lessonId,lessonentity);
		return ResponseEntity.ok(lessons);

	}
	//update
	@PutMapping(value = "updateImage/{classId}/{subId}/{lessonId}", consumes = {"multipart/form-data"})
	public ResponseEntity<String> updateLessonImage(
	        @PathVariable int classId,
	        @PathVariable int subId,
	        @PathVariable int lessonId,
	        @RequestParam(value = "file", required = true) MultipartFile file) {

	    String message = Lessonser.updateLessonImage(classId, subId, lessonId, file);
	    return ResponseEntity.ok(message);
	}
	
	@GetMapping("/lessonscount")
	public ResponseEntity<Long> lessoncount(){
		long count = subjectRepo.count();
		return ResponseEntity.ok(count);
	}
	

}








