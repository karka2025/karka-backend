package com.example.karka.Config;

import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfig {
	
	@Autowired
	jwtfilter jwtfilter;
	
	@Bean
	public PasswordEncoder passwordencoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationmanager(AuthenticationConfiguration congig) throws Exception {
		return congig.getAuthenticationManager();

	}

	@Bean
	public SecurityFilterChain securityfilterchain(HttpSecurity http) throws Exception {
	    return http
	            .cors(withDefaults()) // <-- Enables CORS globally!
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	            		.requestMatchers(HttpMethod.POST, "/Classes/addclass").hasRole("ADMIN")	      
	            		.requestMatchers(HttpMethod.POST, "/Subject/add/{id}").hasRole("ADMIN")
	                    .requestMatchers(HttpMethod.POST, "/auth/log").permitAll()
	                    .requestMatchers(HttpMethod.POST, "/auth/reg").permitAll()
	                    .requestMatchers(HttpMethod.GET, "/Classes/all").permitAll()
	                    .requestMatchers(HttpMethod.GET, "/Subject/all/{classId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "lesson/get/{classId}/{subId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "BBquestion/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "Playlist/get/{lessId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "quiz/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "studyhub/get").permitAll()
	                    .requestMatchers(HttpMethod.GET, "studyhub/subject/get/{classId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "StudyHubLesson/get/{classId}/{subId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "StudyHubQandA/bb/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "StudyHubBIQandA/bI/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "bookinQuiz/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.POST, "comments/add").permitAll()
	                    .requestMatchers(HttpMethod.GET, "comments/get/{lessonId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "comments/all").permitAll()
	                    .requestMatchers(HttpMethod.GET, "Books/pdf/{id}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "Books/class/{classId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "Syllabus/class/{classId}").permitAll()
	                    .requestMatchers(HttpMethod.GET, "Syllabus/pdf/{id}").permitAll()

	                    
	                    .requestMatchers("/playlist/**", "/BBquestion/**", "/lesson/**").permitAll()
	                    
	                    
	                    


	                    .anyRequest().authenticated())
	            .addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class)
	            .build();
	}
	
	  @Bean
	    public CorsConfigurationSource corsConfigurationSource() {
	        CorsConfiguration config = new CorsConfiguration();
	        config.setAllowedOrigins(List.of("http://localhost:5173")); // React app
	        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	        config.setAllowedHeaders(List.of("*"));
	        config.setAllowCredentials(true);

	        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	        source.registerCorsConfiguration("/**", config);
	        return source;
	    }
}
