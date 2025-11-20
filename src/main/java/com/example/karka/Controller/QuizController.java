package com.example.karka.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.karka.Entity.QuizEntity;
import com.example.karka.Repository.QuizRepository;
import com.example.karka.Service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;
    
    @Autowired
    QuizRepository quizRepo;

    //Sava Quiz
    @PostMapping("/add/{lessonId}")
    public ResponseEntity<String> addQuiz(@PathVariable int lessonId, @RequestBody QuizEntity quiz){
        return ResponseEntity.ok(quizService.addQuiz(lessonId, quiz));
    }
    
    //Get Quiz
    @GetMapping("/get/{lessonId}")
    public ResponseEntity<List<QuizEntity>> getQuiz(@PathVariable int lessonId){
        return ResponseEntity.ok(quizService.getQuizByLesson(lessonId));
    }
    
    //update
    @PutMapping("update/{quizId}")
    public ResponseEntity<String> updateQuiz(@PathVariable int quizId, @RequestBody QuizEntity quizData) {
        String message = quizService.updateQuiz(quizId, quizData);
        return ResponseEntity.ok(message);
    }
    
    //delete
    @DeleteMapping("delete/{quizId}")
    public ResponseEntity<String> deleteQuiz(@PathVariable int quizId) {
        String message = quizService.deleteQuiz(quizId);
        return ResponseEntity.ok(message);
    }
    
    @GetMapping("/Quizbbcount")
    public ResponseEntity<Long> Quizcount(){
    	Long count = quizRepo.count();
    	return ResponseEntity.ok(count);
    }


}










