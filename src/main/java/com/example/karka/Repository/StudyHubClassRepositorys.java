package com.example.karka.Repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.karka.Entity.StudyHubClassEntity;

@RequestMapping
public interface StudyHubClassRepositorys extends JpaRepository<StudyHubClassEntity, Integer> {
	Optional<StudyHubClassEntity> findByClassname(String classname);
}
