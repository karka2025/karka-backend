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
import com.example.karka.Entity.StudyHubQandABIEntity;
import com.example.karka.Service.StudyHubQandABIService;

@RestController
@RequestMapping("/StudyHubBIQandA/bI")
public class StudyHubQandABIController {

	 @Autowired
	    private StudyHubQandABIService qnaService;

	    @PostMapping("/add/{lessonId}")
	    public ResponseEntity<String> addQNA(
	            @PathVariable int lessonId,
	            @RequestBody StudyHubQandABIEntity StudyHubQandABI) {

	        return ResponseEntity.ok(qnaService.addQA(lessonId,StudyHubQandABI));
	    }

	    @GetMapping("/get/{lessonId}")
	    public ResponseEntity<List<StudyHubQandABIEntity>> getQAs(@PathVariable int lessonId) {
	        return ResponseEntity.ok(qnaService.getQAsByLesson(lessonId));
	    }
	    
	    
	 // ✅ Update Q&A
	    @PutMapping("/update/{qaId}")
	    public ResponseEntity<String> updateQNA(
	            @PathVariable int qaId,
	            @RequestBody StudyHubQandABIEntity updatedQna) {

	        return ResponseEntity.ok(qnaService.updateQA(qaId, updatedQna));
	    }

	    // ✅ Delete Q&A
	    @DeleteMapping("/delete/{qaId}")
	    public ResponseEntity<String> deleteQNA(@PathVariable int qaId) {
	        return ResponseEntity.ok(qnaService.deleteQA(qaId));
	    }

}













