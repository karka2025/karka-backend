package com.example.karka.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.karka.Entity.StudyHubBookInQuizEntity;
import com.example.karka.Repository.StudyHubBookInQuizRepository;
import com.example.karka.Service.StudyHubBookInQuizService;

@RestController
@RequestMapping("/bookinQuiz")
public class StudyHubBookInQuizController {

    @Autowired
    private StudyHubBookInQuizService quizService;
    
    @Autowired
    private StudyHubBookInQuizRepository quizRepo;

    @PostMapping("/add/{lessonId}")
    public ResponseEntity<String> addQuiz(@PathVariable int lessonId,
                                          @RequestBody StudyHubBookInQuizEntity quiz) {
        return ResponseEntity.ok(quizService.addQuiz(lessonId, quiz));
    }

    @GetMapping("/get/{lessonId}")
    public ResponseEntity<List<StudyHubBookInQuizEntity>> getQuiz(@PathVariable int lessonId) {
        return ResponseEntity.ok(quizService.getQuiz(lessonId));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuiz(@PathVariable int id) {
        return ResponseEntity.ok(quizService.deleteQuiz(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateQuiz(@PathVariable int id,
                                             @RequestBody StudyHubBookInQuizEntity quiz) {
        return ResponseEntity.ok(quizService.updateQuiz(id, quiz));
    }
    
    @GetMapping("/QuizBIcount")
    public ResponseEntity<Long> QuizBIcount(){
    	Long count = quizRepo.count();
    	return ResponseEntity.ok(count);
    }
}











