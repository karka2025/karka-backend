package com.example.karka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.karka.Entity.BookEntity;
import com.example.karka.Entity.ClassEntity;
import com.example.karka.Repository.BookRepository;
import com.example.karka.Repository.ClassRepository;

@Service
public class BookService {

	@Autowired
	private BookRepository bookrepo;

	@Autowired
	private ClassRepository classRepository;

	public String addBook(String title, String color, MultipartFile imageFile, MultipartFile pdfFile, int classId) {

		ClassEntity classEntity = classRepository.findById(classId)
				.orElseThrow(() -> new RuntimeException("Class not found"));

		BookEntity book = new BookEntity();
		book.setTitle(title);
		book.setColor(color);

		try {
			// Save image details
			if (!imageFile.isEmpty()) {
				book.setImageName(imageFile.getOriginalFilename());
				book.setImageType(imageFile.getContentType());
				book.setImageData(imageFile.getBytes());
			}

			// Save PDF details
			if (!pdfFile.isEmpty()) {
				book.setFileName(pdfFile.getOriginalFilename());
				// we reuse imageData for pdf? NO! Better create new field:
				// pdfData → OR use a separate column
				book.setPdfData(pdfFile.getBytes());
			}

		} catch (Exception e) {
			throw new RuntimeException("File upload failed: " + e.getMessage());
		}

		book.setClassEntity(classEntity);
		bookrepo.save(book);

		return "Book, Image & PDF Uploaded Successfully!";
	}

	public List<BookEntity> getBooksByClass(int classId) {
		return bookrepo.findByClassEntityId(classId);
	}

	public BookEntity getBookById(int id) {
		return bookrepo.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
	}

	public String updateBook(int id, int classId, String title, String color, MultipartFile imageFile,
			MultipartFile pdfFile) {

		BookEntity book = bookrepo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));

		ClassEntity classEntity = classRepository.findById(classId)
				.orElseThrow(() -> new RuntimeException("Class not found"));

		book.setTitle(title);
		book.setColor(color);
		book.setClassEntity(classEntity);

		try {
// Update image only if a new one is provided
			if (imageFile != null && !imageFile.isEmpty()) {
				book.setImageName(imageFile.getOriginalFilename());
				book.setImageType(imageFile.getContentType());
				book.setImageData(imageFile.getBytes());
			}

// Update PDF only if a new one is provided
			if (pdfFile != null && !pdfFile.isEmpty()) {
				book.setFileName(pdfFile.getOriginalFilename());
				book.setPdfData(pdfFile.getBytes());
			}

		} catch (Exception e) {
			throw new RuntimeException("File update failed: " + e.getMessage());
		}

		bookrepo.save(book);

		return "Book Updated Successfully!";
	}

	public String deleteBook(int id) {
	    BookEntity book = bookrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Book not found"));

	    bookrepo.delete(book);

	    return "Book Deleted Successfully!";
	}


}
