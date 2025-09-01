package com.lms;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;
    public BookRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Book> getAllBooks() {
        return jdbcTemplate.query("SELECT * FROM books",
                (rs, rowNum) -> new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getBoolean("available")
                ));
    }

    public int addBook(Book book) {
        return jdbcTemplate.update("INSERT INTO books (title, author, genre, available) VALUES (?,?,?,?)",
                book.getTitle(), book.getAuthor(), book.getGenre(), book.isAvailable());
    }

    public int updateBook(Book book) {
        return jdbcTemplate.update("UPDATE books SET title=?, author=?, genre=?, available=? WHERE id=?",
                book.getTitle(), book.getAuthor(), book.getGenre(), book.isAvailable(), book.getId());
    }

    public int deleteBook(int id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id=?", id);
    }
}
