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

import com.example.karka.Entity.StudyHubQandAEntity;
import com.example.karka.Service.StudyHubQandAService;

@RestController
@RequestMapping("/StudyHubQandA/bb")
public class StudyHubQandAController {

    @Autowired
    private StudyHubQandAService qnaService;

    @PostMapping("/add/{lessonId}")
    public ResponseEntity<String> addQNA(
            @PathVariable int lessonId,
            @RequestParam("number") String number,
            @RequestParam("questionText") String questionText,
            @RequestParam("fullAnswer") String fullAnswer,
            @RequestParam(value = "video", required = false) String videoUrl) {

        return ResponseEntity.ok(qnaService.addQA(lessonId, number, questionText, fullAnswer, videoUrl));
    }

    @GetMapping("/get/{lessonId}")
    public ResponseEntity<List<StudyHubQandAEntity>> getQAs(@PathVariable int lessonId) {
        return ResponseEntity.ok(qnaService.getQAsByLesson(lessonId));
    }
    
 // ✅ Update Q&A
    @PutMapping("/update/{qaId}")
    public ResponseEntity<String> updateQNA(
            @PathVariable int qaId,
            @RequestParam("number") String number,
            @RequestParam("questionText") String questionText,
            @RequestParam("fullAnswer") String fullAnswer,
            @RequestParam(value = "video", required = false) String videoUrl) {

        return ResponseEntity.ok(qnaService.updateQA(qaId, number, questionText, fullAnswer, videoUrl));
    }

    // ✅ Delete Q&A
    @DeleteMapping("/delete/{qaId}")
    public ResponseEntity<String> deleteQNA(@PathVariable int qaId) {
        return ResponseEntity.ok(qnaService.deleteQA(qaId));
    }

}

















