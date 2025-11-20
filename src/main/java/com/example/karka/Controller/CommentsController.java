package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.karka.Entity.Comments;
import com.example.karka.Repository.CommentsRepositry;
import com.example.karka.Service.Commentsservice;

@RestController
@RequestMapping("comments")
public class CommentsController {

    @Autowired
    Commentsservice service;
    
    @Autowired
	CommentsRepositry repo;

    @PostMapping("/add")
    public String addComment(@RequestParam String uemail,
                             @RequestParam String utext,
                             @RequestParam int lessonId){
        return service.addcoments(uemail, utext, lessonId);
    }

    @GetMapping("/get/{lessonId}")
    public List<Comments> getComments(@PathVariable int lessonId){
        return service.getComments(lessonId);
    }
    
    @GetMapping("/all")
    public List<Comments> getAllComments(){
        return service.getAll();
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteComment(@PathVariable int id) {
        return service.deleteComment(id);
    }
    
    @GetMapping("/commentscount")
    public ResponseEntity<Long> getallcomcount(){
    	Long count = repo.count();
		return ResponseEntity.ok(count) ;
    }


}













