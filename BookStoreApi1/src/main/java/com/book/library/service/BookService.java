package com.book.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.library.model.Book;
import com.book.library.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	public BookRepository repo;
	
	public void addBook(Book book) {
		repo.save(book);
	}
	
	public List<Book> getBooks(){
		return repo.findAll();
	}
	
	public Book getById(int id) {
		return repo.findById(id).get();
	}
	public void updateBook(int id,Book book) {
		Book existing=repo.findById(id).get();
		if(existing.getId()==id) {
			existing.setAuthor(book.getAuthor());
			existing.setTitle(book.getTitle());
			existing.setCategory(book.getCategory());
			existing.setPrice(book.getPrice());
			existing.setQuantity(book.getQuantity());
			existing.setPublishedDate(book.getPublishedDate());
		}
		repo.save(existing);
	}
	
	public void deleteBook(int id) {
		repo.deleteById(id);
	}
}
