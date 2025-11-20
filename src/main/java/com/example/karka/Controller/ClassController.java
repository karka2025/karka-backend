package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.karka.Entity.ClassEntity;
import com.example.karka.Service.Classservices;

@RestController
@RequestMapping("Classes")
public class ClassController {

	@Autowired
	Classservices classser;

	@PostMapping("/addclass")
	public ResponseEntity<String> addclasses(@RequestBody ClassEntity classentity) {
		try {
			String message = classser.addclass(classentity);
			return ResponseEntity.ok(message); // ✅ Success (200)
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // ❌ Error (400)
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<ClassEntity>> getAllClass() {
		List<ClassEntity> classes = classser.getallclasses();
		return ResponseEntity.ok(classes);
	}

	@GetMapping("/all-with-subjects")
	public ResponseEntity<List<ClassEntity>> getAllClassesWithSubjects() {
		List<ClassEntity> classes = classser.getAllClassesWithSubjects();
		return ResponseEntity.ok(classes);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateclasses(@PathVariable int id, @RequestBody ClassEntity classentity) {
		String message = classser.Updateclass(id, classentity);
		return ResponseEntity.ok(message);
	}

	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteclasses(@PathVariable int id) {
		String message = classser.delclasses(id);
		if ("Class was deleted".equals(message)) {
			return ResponseEntity.ok(message);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
		}
	}
	
	@GetMapping("/classCount")
	public ResponseEntity<Long> getClassCount() {
	    long count = classser.getClassCount();
	    return ResponseEntity.ok(count);
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
