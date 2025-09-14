package com.book.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.book.library.model.Book;
import com.book.library.service.BookService;

@RestController
public class BookController {

	@Autowired
	public BookService service;
	
	@PostMapping("/book")
	public void addBook(@RequestBody Book book) {
		service.addBook(book);
	}
	
	@GetMapping("/book")
	public List<Book> getBooks(){
		return service.getBooks();
	}
	
	@GetMapping("/book/{id}")
	public Book getById(@PathVariable int id) {
		return service.getById(id);
	}
	
	@PutMapping("/book/{id}")
	public void updateBook(@PathVariable int id,@RequestBody Book book) {
		service.updateBook(id, book);
	}
	@DeleteMapping("/book/{id}")
	public void deleteBook(@PathVariable int id) {
		service.deleteBook(id);
	}
}
