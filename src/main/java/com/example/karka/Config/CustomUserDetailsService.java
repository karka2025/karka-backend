package com.example.karka.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.karka.Entity.userentity;
import com.example.karka.Repository.userRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	userRepository userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		userentity user = userRepo.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("UserEmail not found..."));

		return new CustomUserDetails(user);

	}
}
