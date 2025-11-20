package com.example.karka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.StudyHubClassEntity;
import com.example.karka.Entity.StudyHubSubjectEntity;
import com.example.karka.Repository.StudyHubClassRepositorys;
import com.example.karka.Repository.StudyHubSubjectRepository;

@Service
public class StudyHubSubjectservice {

    @Autowired
    private StudyHubClassRepositorys classRepo;

    @Autowired
    private StudyHubSubjectRepository subjectRepo;

    
    //add subjects
    public String addSubject(int classId, String subjectname, MultipartFile imageFile) {

        StudyHubClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class Not Found with ID: " + classId));

        // ✅ Check duplicate subject name for same class
        if (subjectRepo.existsBySubjectnameAndStudyHubClassId(subjectname, classId)) {
            return "Subject already exists for this class!";
        }

        try {
            StudyHubSubjectEntity subject = new StudyHubSubjectEntity();
            subject.setSubjectname(subjectname);
            subject.setImageName(imageFile.getOriginalFilename());
            subject.setImageType(imageFile.getContentType());
            subject.setImageData(imageFile.getBytes());
            subject.setStudyHubClass(classEntity);

            subjectRepo.save(subject);

            return "Subject added successfully";

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to upload subject image", e);
        }
    }


    //get all subjects
    public List<StudyHubSubjectEntity> getSubjectsByClass(int classId) {
        return subjectRepo.findByStudyHubClassId(classId);
    }

	//update things
	public String updateSubject(int subjectId, String subjectname, MultipartFile imageFile) {

	    StudyHubSubjectEntity subject = subjectRepo.findById(subjectId)
	            .orElseThrow(() -> new RuntimeException("Subject Not Found with ID: " + subjectId));

	    subject.setSubjectname(subjectname);

	    // If new image uploaded → replace
	    if (imageFile != null && !imageFile.isEmpty()) {
	        try {
	            subject.setImageName(imageFile.getOriginalFilename());
	            subject.setImageType(imageFile.getContentType());
	            subject.setImageData(imageFile.getBytes());
	        } catch (Exception e) {
	            throw new RuntimeException("Image Update Failed", e);
	        }
	    }

	    subjectRepo.save(subject);

	    return "Subject updated successfully ✅";
	}

	//delete 
	public String deleteSubject(int subjectId) {
	    if (!subjectRepo.existsById(subjectId)) {
	        return "Subject Not Found";
	    }
	    subjectRepo.deleteById(subjectId);
	    return "Subject deleted successfully";
	}


	
	
	
}































