package com.example.karka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.BookEntity;
import com.example.karka.Service.BookService;

@RestController
@RequestMapping("Books")
public class BookController {

	@Autowired
	private BookService bookService;

	// ⭐ ADD BOOK
	@PostMapping("/add/{classId}")
	public ResponseEntity<String> addBook(
	        @RequestParam("title") String title,
	        @RequestParam("color") String color,
	        @RequestParam("image") MultipartFile imageFile,    // ← Image file
	        @RequestParam("pdf") MultipartFile pdfFile,        // ← PDF file
	        @PathVariable int classId) {

	    String message = bookService.addBook(title, color, imageFile, pdfFile, classId);
	    return ResponseEntity.ok(message);
	}
	
	// ⭐ GET BOOKS BY CLASS ID
	@GetMapping("/class/{classId}")
	public ResponseEntity<?> getBooksByClass(@PathVariable int classId) {
	    return ResponseEntity.ok(bookService.getBooksByClass(classId));
	}

	@GetMapping("/pdf/{id}")
	public ResponseEntity<byte[]> downloadPdf(@PathVariable int id) {
	    BookEntity book = bookService.getBookById(id);

	    return ResponseEntity.ok()
	            .header("Content-Disposition", "attachment; filename=" + book.getFileName())
	            .body(book.getPdfData());
	}
	
	
	@PutMapping("/update/{id}/{classId}")
	public ResponseEntity<String> updateBook(
	        @PathVariable int id,
	        @PathVariable int classId,
	        @RequestParam("title") String title,
	        @RequestParam("color") String color,
	        @RequestParam(value = "image", required = false) MultipartFile imageFile,
	        @RequestParam(value = "pdf", required = false) MultipartFile pdfFile
	) {
	    String message = bookService.updateBook(id, classId, title, color, imageFile, pdfFile);
	    return ResponseEntity.ok(message);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteBook(@PathVariable int id) {
	    String message = bookService.deleteBook(id);
	    return ResponseEntity.ok(message);
	}



	
	
	
}
