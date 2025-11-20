package com.example.karka.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.PlaylistEntity;

@Repository
public interface PlaylistRepositry extends JpaRepository<PlaylistEntity, Integer>{

	List<PlaylistEntity> findByLessonEntity_Id(int lessId);

}
