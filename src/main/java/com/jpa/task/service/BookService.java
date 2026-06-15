package com.jpa.task.service;

import com.jpa.task.dto.BookRequest;
import com.jpa.task.dto.BookResponse;
import com.jpa.task.entity.Book;
import com.jpa.task.exception.BookNotFoundException;
import com.jpa.task.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> findAll(String title) {
        if (title == null || title.isBlank()) {
            return bookRepository.findAll()
                    .stream()
                    .map(this::toResponse)
                    .toList();
        }
        return bookRepository.findByTitleContainingIgnoreCase(title.trim())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public BookResponse findById(Long id) {
        return toResponse(findEntityById(id));
    }

    public BookResponse create(BookRequest request) {
        validate(request);
        Book book = toEntity(request);
        return toResponse(bookRepository.save(book));
    }

    public BookResponse update(Long id, BookRequest request) {
        validate(request);
        Book existingBook = findEntityById(id);
        existingBook.setTitle(request.getTitle());
        existingBook.setAuthor(request.getAuthor());
        existingBook.setIsbn(request.getIsbn());
        existingBook.setPublishedDate(request.getPublishedDate());
        existingBook.setAvailable(request.isAvailable());
        return toResponse(bookRepository.save(existingBook));
    }

    public void delete(Long id) {
        Book book = findEntityById(id);
        bookRepository.delete(book);
    }

    private Book findEntityById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    private void validate(BookRequest request) {
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Book title is required");
        }
        if (request.getAuthor() == null || request.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Book author is required");
        }
    }

    private Book toEntity(BookRequest request) {
        return new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublishedDate(),
                request.isAvailable()
        );
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublishedDate(),
                book.isAvailable()
        );
    }
}
