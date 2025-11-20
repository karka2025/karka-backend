package com.example.karka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Service.SyllabusService;

@RestController
@RequestMapping("Syllabus")
@CrossOrigin
public class SyllabusController {

    @Autowired
    private SyllabusService syllabusService;

    // ⭐ ADD SYLLABUS
    @PostMapping("/add/{classId}")
    public ResponseEntity<String> addSyllabus(
            @PathVariable int classId,
            @RequestParam("subjectName") String subjectName,
            @RequestParam("color") String color,
            @RequestParam("image") MultipartFile imageFile,
            @RequestParam("pdf") MultipartFile pdfFile
    ) {
        return ResponseEntity.ok(
            syllabusService.addSyllabus(subjectName, color, imageFile, pdfFile, classId)
        );
    }

    // ⭐ GET BY CLASS ID
    @GetMapping("/class/{classId}")
    public ResponseEntity<?> getByClass(@PathVariable int classId) {
        return ResponseEntity.ok(syllabusService.getByClass(classId));
    }


    // ⭐ UPDATE SYLLABUS
    @PutMapping("/update/{id}/{classId}")
    public ResponseEntity<String> updateSyllabus(
            @PathVariable int id,
            @PathVariable int classId,
            @RequestParam("subjectName") String subjectName,
            @RequestParam("color") String color,
            @RequestParam(value = "image", required = false) MultipartFile imageFile,
            @RequestParam(value = "pdf", required = false) MultipartFile pdfFile
    ) {
        return ResponseEntity.ok(
            syllabusService.updateSyllabus(id, classId, subjectName, color, imageFile, pdfFile)
        );
    }

    // ⭐ DELETE SYLLABUS
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        return ResponseEntity.ok(syllabusService.deleteSyllabus(id));
    }

    // ⭐ DOWNLOAD PDF
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable int id) {
        var syllabus = syllabusService.getById(id);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=" + syllabus.getFileName())
                .body(syllabus.getPdfData());
    }

 
}
