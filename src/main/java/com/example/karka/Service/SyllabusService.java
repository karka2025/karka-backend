package com.example.karka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.ClassEntity;
import com.example.karka.Entity.SyllabusEntity;
import com.example.karka.Repository.ClassRepository;
import com.example.karka.Repository.SyllabusRepository;

@Service
public class SyllabusService {

    @Autowired
    private SyllabusRepository syllabusRepo;

    @Autowired
    private ClassRepository classRepo;

    // ⭐ ADD SYLLABUS
    public String addSyllabus(String subjectName, String color,
                              MultipartFile imageFile, MultipartFile pdfFile,
                              int classId) {

        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        SyllabusEntity syllabus = new SyllabusEntity();
        syllabus.setSubjectName(subjectName);
        syllabus.setColor(color);
        syllabus.setClassEntity(classEntity);

        try {
            // ⭐ Save IMAGE
            if (imageFile != null && !imageFile.isEmpty()) {
                syllabus.setImageName(imageFile.getOriginalFilename());
                syllabus.setImageType(imageFile.getContentType());
                syllabus.setImageData(imageFile.getBytes());
            }

            // ⭐ Save PDF
            if (pdfFile != null && !pdfFile.isEmpty()) {
                syllabus.setFileName(pdfFile.getOriginalFilename());
                syllabus.setPdfData(pdfFile.getBytes());
            }

        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }

        syllabusRepo.save(syllabus);
        return "Syllabus Added Successfully!";
    }

    // ⭐ GET BY CLASS
    public List<SyllabusEntity> getByClass(int classId) {
        return syllabusRepo.findByClassEntityId(classId);
    }

    // ⭐ GET BY ID
    public SyllabusEntity getById(int id) {
        return syllabusRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Syllabus not found with ID: " + id));
    }

    // ⭐ UPDATE SYLLABUS
    public String updateSyllabus(int id, int classId, String subjectName, String color,
                                 MultipartFile imageFile, MultipartFile pdfFile) {

        SyllabusEntity syllabus = getById(id);

        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        syllabus.setSubjectName(subjectName);
        syllabus.setColor(color);
        syllabus.setClassEntity(classEntity);

        try {
            // ⭐ Update image only if new file is provided
            if (imageFile != null && !imageFile.isEmpty()) {
                syllabus.setImageName(imageFile.getOriginalFilename());
                syllabus.setImageType(imageFile.getContentType());
                syllabus.setImageData(imageFile.getBytes());
            }

            // ⭐ Update PDF only if new file is provided
            if (pdfFile != null && !pdfFile.isEmpty()) {
                syllabus.setFileName(pdfFile.getOriginalFilename());
                syllabus.setPdfData(pdfFile.getBytes());
            }

        } catch (Exception e) {
            throw new RuntimeException("Error updating files: " + e.getMessage());
        }

        syllabusRepo.save(syllabus);
        return "Syllabus Updated Successfully!";
    }

    // ⭐ DELETE SYLLABUS
    public String deleteSyllabus(int id) {
        SyllabusEntity syllabus = getById(id);
        syllabusRepo.delete(syllabus);
        return "Syllabus Deleted Successfully!";
    }
}
