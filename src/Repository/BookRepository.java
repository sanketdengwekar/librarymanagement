package Repository;

import entity.BookEntity;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void add(BookEntity book);
    void remove(String isbn);
    Optional<BookEntity> findByIsbn(String isbn);
    List<BookEntity> findAll();

}
