package com.example.karka.Service;

import java.io.IOException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Dto.AuthResponse;
import com.example.karka.Dto.profiledto;
import com.example.karka.Entity.userentity;
import com.example.karka.Repository.userRepository;

@Service
public class userservice {

	@Autowired
	userRepository userRepo;

	@Autowired
	PasswordEncoder password;

	public String register(userentity user) {

		Optional<userentity> exiting = userRepo.findByEmail(user.getEmail());

		if (exiting.isPresent()) {
			return "User Already There";
		}

		if (user.getPassword() != null && user.getPassword().equals(user.getConfirmpassword())) {
			user.setPassword(password.encode(user.getPassword()));
			userRepo.save(user);
			return "Register Successfully";
		}

		return "Password did not match";

	}

//profile update
	public String updateprofileimg(String email, MultipartFile image) {
		Optional<userentity> exiting = userRepo.findByEmail(email);
		if (exiting.isPresent()) {
			userentity userprofile = exiting.get();

			try {
				userprofile.setImageName(image.getOriginalFilename());
				userprofile.setImagetype(image.getContentType());
				userprofile.setImageData(image.getBytes());

			} catch (IOException e) {
				e.printStackTrace();
				return "Failed to update profile image";
			}
			userRepo.save(userprofile);
			return "Your Profile Updated";
		}
		return "User Not Found";
	}

	// user detete
	public String deluser(String email) {
		Optional<userentity> userOpt  = userRepo.findByEmail(email);
		if (userOpt .isPresent()) {
			userRepo.delete(userOpt.get());
			return "Log out Successfully";
		}
		return "User not found";
	}

}
