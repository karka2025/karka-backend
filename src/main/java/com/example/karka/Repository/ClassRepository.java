package com.example.karka.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.karka.Entity.ClassEntity;

@Repository
public interface ClassRepository extends JpaRepository<ClassEntity, Integer>{
		Optional<ClassEntity> findByclassName(String classname);
}
