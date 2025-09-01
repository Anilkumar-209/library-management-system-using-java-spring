package com.lms;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    // Preload some books so GET /books is not empty
    public BookService() {
        books.add(new Book(1, "Java Basics", "John Doe", "Programming", true));
        books.add(new Book(2, "Spring Boot Guide", "Jane Smith", "Programming", true));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void updateBook(Book updatedBook) {
        Optional<Book> bookOpt = books.stream()
                .filter(b -> b.getId() == updatedBook.getId())
                .findFirst();
        bookOpt.ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setGenre(updatedBook.getGenre());
            book.setAvailable(updatedBook.isAvailable());
        });
    }

    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}
