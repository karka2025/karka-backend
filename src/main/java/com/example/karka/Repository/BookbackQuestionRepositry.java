package com.example.karka.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.karka.Entity.BookbackQuestionEntity;

@RestControllerAdvice
public interface BookbackQuestionRepositry extends JpaRepository<BookbackQuestionEntity, Integer>{
	  List<BookbackQuestionEntity> findByLessonEntity_Id(int lessonId);
	  Optional<BookbackQuestionEntity> findByNumber(String string);

}
