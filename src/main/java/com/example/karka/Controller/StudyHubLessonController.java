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

import com.example.karka.Entity.StudyHubLessonEntity;
import com.example.karka.Service.StudyHubLessonService;

@RestController
@RequestMapping("StudyHubLesson")
public class StudyHubLessonController {

	@Autowired
	StudyHubLessonService lessonService;

	@PostMapping("/add/{classId}/{subId}")
	public ResponseEntity<String> addLesson(@PathVariable int classId, @PathVariable int subId,
			@RequestParam("number") String number, @RequestParam("title") String title,
			@RequestParam("desc") String desc, @RequestParam("image") MultipartFile imageFile) {

		String message = lessonService.addLesson(classId, subId, number, title, desc, imageFile);
		return ResponseEntity.ok(message);
	}

	@GetMapping("/get/{classId}/{subId}")
	public ResponseEntity<List<StudyHubLessonEntity>> getLessons(@PathVariable int classId, @PathVariable int subId) {

		List<StudyHubLessonEntity> lessons = lessonService.getLessons(classId, subId);
		return ResponseEntity.ok(lessons);
	}
	
	// ✅ Update Lesson
	@PutMapping("/update/{lessonId}")
	public ResponseEntity<String> updateLesson(
	        @PathVariable int lessonId,
	        @RequestParam("number") String number,
	        @RequestParam("title") String title,
	        @RequestParam("desc") String desc,
	        @RequestParam(value = "image", required = false) MultipartFile imageFile) {

	    String message = lessonService.updateLesson(lessonId, number, title, desc, imageFile);
	    return ResponseEntity.ok(message);
	}

	// ✅ Delete Lesson
	@DeleteMapping("/delete/{lessonId}")
	public ResponseEntity<String> deleteLesson(@PathVariable int lessonId) {
	    String message = lessonService.deleteLesson(lessonId);
	    return ResponseEntity.ok(message);
	}

}
