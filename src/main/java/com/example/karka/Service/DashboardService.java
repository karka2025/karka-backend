package com.example.karka.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.karka.Repository.LoginHistoryRepository;

@Service
public class DashboardService {

	@Autowired
	private LoginHistoryRepository loginRepo;

	public List<Map<String, Object>> getUserLoginGrowth() {

		List<Object[]> result = loginRepo.countLoginsByMonth();
		List<Map<String, Object>> data = new ArrayList<>();

		String[] months = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec" };

		for (Object[] row : result) {
			int monthIndex = ((Integer) row[0]) - 1;
			Long count = (Long) row[1];

			data.add(Map.of("month", months[monthIndex], "students", count));
		}

		return data;
	}
}
