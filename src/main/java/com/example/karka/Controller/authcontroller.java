package com.example.karka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.logdto;
import com.example.karka.Config.CustomUserDetailsService;
import com.example.karka.Config.JwtUtil;
import com.example.karka.Dto.AuthResponse;
import com.example.karka.Dto.profiledto;
import com.example.karka.Dto.userResponse;
import com.example.karka.Entity.LoginHistory;
import com.example.karka.Entity.userentity;
import com.example.karka.Repository.LoginHistoryRepository;
import com.example.karka.Repository.userRepository;
import com.example.karka.Service.userservice;

@RestController
@RequestMapping("/auth")
public class authcontroller {

	@Autowired
	JwtUtil jwtutil;

	@Autowired
	AuthenticationManager authmanager;

	@Autowired
	userservice userser;

	@Autowired
	userRepository userRepo;

	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	LoginHistoryRepository loginHistoryRepo;



	@PostMapping("/reg")
	public ResponseEntity<String> register(@RequestBody userentity user) {
		String message = userser.register(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	@PostMapping("/log")
	public ResponseEntity<AuthResponse> loguser(@RequestBody logdto loguser) {
		Authentication authentication = authmanager
				.authenticate(new UsernamePasswordAuthenticationToken(loguser.email(), loguser.password()));
		UserDetails userdetails = customUserDetailsService.loadUserByUsername(loguser.email());

		String token = jwtutil.generateToken(userdetails.getUsername());
		userentity exUser = userRepo.findByEmail(userdetails.getUsername()).get();

		loginHistoryRepo.save(new LoginHistory(loguser.email()));

		
		userResponse user = new userResponse(exUser.getId(), exUser.getName(), exUser.getEmail(), exUser.getRole());
		AuthResponse res = new AuthResponse(token, user);

		return ResponseEntity.status(200).body(res);

	}

	@PostMapping("/update/{email}")
	public ResponseEntity<String> profileupdate(@PathVariable String email, @RequestParam MultipartFile image) {
		String message = userser.updateprofileimg(email, image);
		return ResponseEntity.ok(message);

	}

	@DeleteMapping("/delete/{email}")
	public ResponseEntity<String> User(@PathVariable String email) {
		String message = userser.deluser(email);
		return ResponseEntity.status(200).body(message);
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getscount(){
		Long count = userRepo.count();
		return ResponseEntity.ok(count);
	}
	

}









