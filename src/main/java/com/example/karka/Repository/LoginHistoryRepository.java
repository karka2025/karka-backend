package com.example.karka.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.karka.Entity.LoginHistory;

@Repository
public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long> {

	@Query("SELECT MONTH(l.loginTime), COUNT(l) FROM LoginHistory l GROUP BY MONTH(l.loginTime)")
	List<Object[]> countLoginsByMonth();
}
