package com.example.karka.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.userentity;

@Repository
public interface userRepository extends JpaRepository<userentity, Integer> {
	Optional<userentity> findByEmail(String email);

}
