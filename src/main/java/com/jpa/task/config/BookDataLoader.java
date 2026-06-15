package com.jpa.task.config;

import com.jpa.task.entity.Book;
import com.jpa.task.repository.BookRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BookDataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    public BookDataLoader(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() > 0) {
            return;
        }

        bookRepository.save(new Book(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                LocalDate.of(2008, 8, 1),
                true
        ));
        bookRepository.save(new Book(
                "Effective Java",
                "Joshua Bloch",
                "9780134685991",
                LocalDate.of(2018, 1, 6),
                true
        ));
        bookRepository.save(new Book(
                "Spring in Action",
                "Craig Walls",
                "9781617297571",
                LocalDate.of(2022, 3, 8),
                false
        ));
    }
}
