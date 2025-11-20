package com.example.karka.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.karka.Entity.ClassEntity;
import com.example.karka.Repository.ClassRepository;

@Service
public class Classservices {

	@Autowired
	ClassRepository classrepo;

	// add classes
	public String addclass(ClassEntity classentity) {

		Optional<ClassEntity> existing = classrepo.findByclassName(classentity.getClassName());
		if (existing.isPresent()) {
			throw new RuntimeException("❌ This Class already exists!");
		}

		classrepo.save(classentity);
		return "✅ Class added successfully!";
	}

	// get all classes
	public List<ClassEntity> getallclasses() {
		return classrepo.findAll();
	}

	// class update
	public String Updateclass(int id, ClassEntity classentity) {

	    Optional<ClassEntity> extiting = classrepo.findById(id);
	    if (extiting.isPresent()) {
	        ClassEntity dbClass = extiting.get();

	        dbClass.setClassIcon(classentity.getClassIcon());
	        dbClass.setClassName(classentity.getClassName());  
	        dbClass.setClassLevel(classentity.getClassLevel());
	        dbClass.setBgColor(classentity.getBgColor());
	        dbClass.setIconColor(classentity.getIconColor());

	        classrepo.save(dbClass);
	        return "Class was updated successfully";
	    } else {
	        return "Class not found";
	    }
	}


	public String delclasses(int id) {
		if (classrepo.existsById(id)) {
			classrepo.deleteById(id);
			return "Class was deleted";
		}
		return "Class not found";
	}

	// get call classs
	public List<ClassEntity> getAllClassesWithSubjects() {
		return classrepo.findAll(); // subjects will be included if EAGER
	}

	//count da kanna
	public long getClassCount() {
		return classrepo.count();
	}

}
