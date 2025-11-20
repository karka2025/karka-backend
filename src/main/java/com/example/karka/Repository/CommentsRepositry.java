package com.example.karka.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.Comments;

@Repository
public interface CommentsRepositry extends JpaRepository<Comments,Integer>{
	List<Comments> findByLessonId(int lessonId);
}
