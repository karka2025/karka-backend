package com.example.karka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.StudyHubClassEntity;
import com.example.karka.Entity.StudyHubLessonEntity;
import com.example.karka.Entity.StudyHubSubjectEntity;
import com.example.karka.Repository.StudyHubClassRepositorys;
import com.example.karka.Repository.StudyHubLessonRepository;
import com.example.karka.Repository.StudyHubSubjectRepository;

@Service
public class StudyHubLessonService {

	@Autowired
	StudyHubLessonRepository lessonRepo;

	@Autowired
	StudyHubClassRepositorys classRepo;

	@Autowired
	StudyHubSubjectRepository subjectRepo;

	public String addLesson(int classId, int subId, String number, String title, String desc, MultipartFile imageFile) {

		// ✅ Check Class exists
		StudyHubClassEntity classEntity = classRepo.findById(classId)
				.orElseThrow(() -> new RuntimeException("Class Not Found with ID: " + classId));

		// ✅ Check Subject exists
		StudyHubSubjectEntity subjectEntity = subjectRepo.findById(subId)
				.orElseThrow(() -> new RuntimeException("Subject Not Found with ID: " + subId));

		try {
			StudyHubLessonEntity lesson = new StudyHubLessonEntity();
			lesson.setNumber(number);
			lesson.setTitle(title);
			lesson.setDesc(desc);
			lesson.setImageName(imageFile.getOriginalFilename());
			lesson.setImageType(imageFile.getContentType());
			lesson.setImageData(imageFile.getBytes());
			lesson.setStudyHubClass(classEntity);
			lesson.setStudyHubSubject(subjectEntity);

			lessonRepo.save(lesson);

			return "Lesson added successfully";

		} catch (Exception e) {
			throw new RuntimeException("Failed to upload lesson image", e);
		}
	}

	//get that kannan
	 public List<StudyHubLessonEntity> getLessons(int classId, int subId) {
	        return lessonRepo.findByStudyHubClassIdAndStudyHubSubjectId(classId, subId);
	    }
	 
	 //update
	 public String updateLesson(int lessonId, String number, String title, String desc, MultipartFile imageFile) {

		    StudyHubLessonEntity lesson = lessonRepo.findById(lessonId)
		            .orElseThrow(() -> new RuntimeException("Lesson Not Found with ID: " + lessonId));

		    // ✅ Duplicate check (if user changes name)
		    if (lessonRepo.findByTitleAndStudyHubClassIdAndStudyHubSubjectId(title,
		            lesson.getStudyHubClass().getId(), lesson.getStudyHubSubject().getId())
		            .filter(l -> l.getId() != lessonId)
		            .isPresent()) {
		        return "Lesson with this title already exists!";
		    }

		    try {
		        lesson.setNumber(number);
		        lesson.setTitle(title);
		        lesson.setDesc(desc);

		        if (imageFile != null && !imageFile.isEmpty()) {
		            lesson.setImageName(imageFile.getOriginalFilename());
		            lesson.setImageType(imageFile.getContentType());
		            lesson.setImageData(imageFile.getBytes());
		        }

		        lessonRepo.save(lesson);
		        return "Lesson updated successfully";

		    } catch (Exception e) {
		        throw new RuntimeException("Failed to update lesson", e);
		    }
		}

	 //delete
		public String deleteLesson(int lessonId) {
		    if (!lessonRepo.existsById(lessonId)) {
		        return "Lesson not found!";
		    }
		    lessonRepo.deleteById(lessonId);
		    return "Lesson deleted successfully";
		}

}
