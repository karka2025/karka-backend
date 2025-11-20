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

import com.example.karka.Entity.BookbackQuestionEntity;
import com.example.karka.Service.BookbackQuestionService;

@RestController
@RequestMapping("/BBquestion")
public class BookbackQuestionController {
	
	@Autowired
	BookbackQuestionService BBquestionservice;
	

	

	//BBquestionadd
	@PostMapping("add/{lessonId}")
	public ResponseEntity<String> addBBquestion(@PathVariable int lessonId,@RequestBody BookbackQuestionEntity BBquestionadd){
		String message = BBquestionservice.addBBquestions(lessonId,BBquestionadd);
		return ResponseEntity.ok(message);
		
	}
	
	//BBquestionget
	@GetMapping("get/{lessonId}")
    public ResponseEntity<List<BookbackQuestionEntity>> getBookbackQuestions(@PathVariable int lessonId) {
        List<BookbackQuestionEntity> questions = BBquestionservice.getBookbackQuestions(lessonId);
        return ResponseEntity.ok(questions);
    }
	
	//BBquestiongetupdate
	@PutMapping("update/{lessonId}/{questionId}")
	public ResponseEntity<String> updateBBquestion(
	        @PathVariable int lessonId,
	        @PathVariable int questionId,
	        @RequestBody BookbackQuestionEntity updatedQuestion) {

	    String message = BBquestionservice.updateBookbackQuestion(lessonId, questionId, updatedQuestion);
	    return ResponseEntity.ok(message);
	}
	
	//BBquestiongetdelete
	@DeleteMapping("del/{lessonId}/{questionId}")
	public ResponseEntity<String> deleteBBquestion(
	        @PathVariable int lessonId,
	        @PathVariable int questionId) {

	    String message = BBquestionservice.deleteBookbackQuestion(lessonId, questionId);
	    return ResponseEntity.ok(message);
	}
	
	@DeleteMapping("del/all/{lessonId}")
	public ResponseEntity<String> deleteAllQuestionsByLesson(@PathVariable int lessonId) {
	    String message = BBquestionservice.deleteAllQuestionsByLesson(lessonId);
	    return ResponseEntity.ok(message);
	}




}
