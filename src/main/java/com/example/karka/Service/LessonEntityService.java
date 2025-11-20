package com.example.karka.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.ClassEntity;
import com.example.karka.Entity.LessonEntity;
import com.example.karka.Entity.SubjectEntity;
import com.example.karka.Repository.ClassRepository;
import com.example.karka.Repository.LessonEntityRepository;
import com.example.karka.Repository.Subjectrepository;

@Service
public class LessonEntityService {

	@Autowired
	ClassRepository classrepo;

	@Autowired
	Subjectrepository subjectRepo;

	@Autowired
	LessonEntityRepository Lessonrepo;

	// add all lessons
	public String addLessonWithImage(int classId, int subId, String title, String desc, String color,
			MultipartFile file) {
		Optional<ClassEntity> existingClass = classrepo.findById(classId);
		if (existingClass.isEmpty()) {
			return "❌ The class not found!";
		}

		Optional<SubjectEntity> existingSubject = subjectRepo.findById(subId);
		if (existingSubject.isEmpty()) {
			return "❌ The subject not found!";
		}

		LessonEntity lesson = new LessonEntity();
		lesson.setTitle(title);
		lesson.setDesc(desc);
		lesson.setColor(color);

		try {
			if (file != null && !file.isEmpty()) {
				lesson.setImageName(file.getOriginalFilename());
				lesson.setImageType(file.getContentType());
				lesson.setImageData(file.getBytes());
			}
		} catch (Exception e) {
			return "⚠️ Error while processing image: " + e.getMessage();
		}

		lesson.setClassentity(existingClass.get());
		lesson.setSubjectentity(existingSubject.get());

		Lessonrepo.save(lesson);
		return "✅ Lesson saved successfully with image!";

	}

//	public String addlesson(int classId, int subId, LessonEntity lesson) {
//		Optional<ClassEntity> Classextiting = classrepo.findById(classId);
//		if (Classextiting.isEmpty()) {
//			return "The Class Not Found";
//		}
//		ClassEntity theclass = Classextiting.get();
//
//		Optional<SubjectEntity> Subextiting = subjectRepo.findById(subId);
//		if (Subextiting.isEmpty()) {
//			return "The Sublect Not Found";
//		}
//		SubjectEntity thesubject = Subextiting.get();
//
//		lesson.setClassentity(Classextiting.get());
//		lesson.setSubjectentity(Subextiting.get());
//
//		Lessonrepo.save(lesson);
//		return "Lesson was Save SuccessFully";
//	}

	// getalllessons
	public List<LessonEntity> getalllessons(int classId, int subId) {
		Optional<ClassEntity> Classextiting = classrepo.findById(classId);
		if (Classextiting.isEmpty()) {
			throw new RuntimeException("Class is not found: " + classId);
		}
		Optional<SubjectEntity> Subextiting = subjectRepo.findById(subId);
		if (Subextiting.isEmpty()) {
			throw new RuntimeException("Class is not found: " + subId);
		}

		return Lessonrepo.findByClassentity_IdAndSubjectentity_Id(classId, subId);
	}

	public String deleteessons(int classId, int subId, int lessonId) {
		Optional<ClassEntity> Classextiting = classrepo.findById(classId);
		if (Classextiting.isEmpty()) {
			throw new RuntimeException("Class is not found: " + classId);
		}
		Optional<SubjectEntity> Subextiting = subjectRepo.findById(subId);
		if (Subextiting.isEmpty()) {
			throw new RuntimeException("Class is not found: " + subId);
		}
		Optional<LessonEntity> lessonOpt = Lessonrepo.findById(lessonId);
		if (lessonOpt.isEmpty()) {
			throw new RuntimeException("❌ Lesson not found with ID: " + lessonId);
		}

		LessonEntity lessons = lessonOpt.get();

		if (lessons.getClassentity().getId() != classId || lessons.getSubjectentity().getId() != subId) {
			throw new RuntimeException("❌ This lesson doesn’t belong to the given class or subject.");
		}

		Lessonrepo.delete(lessons);
		return "✅ Lesson deleted successfully (ID: " + lessonId + ")";

	}

	//update lessons by json not images
	public String updateLesson(int classId, int subId, int lessonId, LessonEntity updatedLesson) {

		// Check class & subject existence
		ClassEntity classEntity = classrepo.findById(classId)
				.orElseThrow(() -> new RuntimeException("❌ Class not found: " + classId));

		SubjectEntity subjectEntity = subjectRepo.findById(subId)
				.orElseThrow(() -> new RuntimeException("❌ Subject not found: " + subId));

		// Check lesson existence
		LessonEntity lesson = Lessonrepo.findById(lessonId)
				.orElseThrow(() -> new RuntimeException("❌ Lesson not found: " + lessonId));

		// Validate ownership
		if (lesson.getClassentity().getId() != classId || lesson.getSubjectentity().getId() != subId) {
			throw new RuntimeException("❌ This lesson doesn’t belong to the given class or subject.");
		}

		// ✅ Update fields
		lesson.setTitle(updatedLesson.getTitle());
		lesson.setDesc(updatedLesson.getDesc());
		lesson.setColor(updatedLesson.getColor());

		Lessonrepo.save(lesson);

		return "✅ Lesson updated successfully (ID: " + lessonId + ")";
	}
	
	//	//update lessons by images kannana
	public String updateLessonImage(int classId, int subId, int lessonId, MultipartFile file) {
 
	    ClassEntity classEntity = classrepo.findById(classId)
	            .orElseThrow(() -> new RuntimeException("❌ Class not found: " + classId));

	  
	    SubjectEntity subjectEntity = subjectRepo.findById(subId)
	            .orElseThrow(() -> new RuntimeException("❌ Subject not found: " + subId));

	    
	    LessonEntity lesson = Lessonrepo.findById(lessonId)
	            .orElseThrow(() -> new RuntimeException("❌ Lesson not found: " + lessonId));

	 
	    if (lesson.getClassentity().getId() != classId || lesson.getSubjectentity().getId() != subId) {
	        throw new RuntimeException("❌ This lesson doesn’t belong to the given class or subject.");
	    }

	
	    try {
	        lesson.setImageName(file.getOriginalFilename());
	        lesson.setImageType(file.getContentType());
	        lesson.setImageData(file.getBytes());
	        Lessonrepo.save(lesson);
	        return "Lesson image updated successfully (ID: " + lessonId + ")";
	    } catch (Exception e) {
	        throw new RuntimeException("Failed to update image: " + e.getMessage());
	    }
	}


}
