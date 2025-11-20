package com.example.karka.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.Comments;
import com.example.karka.Repository.CommentsRepositry;
import com.example.karka.Repository.StudyHubLessonRepository;

@Service
public class Commentsservice {

	@Autowired
	CommentsRepositry repo;

	@Autowired
	StudyHubLessonRepository lessonRepo;

	//add
	public String addcoments(String uemail, String text, int lessonId) {

		var lesson = lessonRepo.findById(lessonId).orElseThrow(() -> new RuntimeException("Lesson Not Found"));

		Comments c = new Comments();
		c.setUsername(uemail);
		c.setUsertext(text);
		c.setLesson(lesson);

		repo.save(c);
		return "Comment Added";
	}

	//get
	public List<Comments> getComments(int lessonId) {
		return repo.findByLessonId(lessonId);
	}

	public List<Comments> getAll() {
	    return repo.findAll();
	}

	public String deleteComment(int id) {
	    if (!repo.existsById(id)) {
	        throw new RuntimeException("Comment not found");
	    }

	    repo.deleteById(id);
	    return "Comment deleted successfully";
	}


}












