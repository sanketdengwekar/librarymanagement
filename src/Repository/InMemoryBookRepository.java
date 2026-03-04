package Repository;

import entity.BookEntity;

import java.util.*;

public class InMemoryBookRepository implements BookRepository {
    private Map<String, BookEntity> books = new HashMap<>();

    @Override
    public void add(BookEntity book) {
        books.put(book.getIsbn(), book);
    }

    @Override
    public void remove(String isbn) {
        books.remove(isbn);
    }

    @Override
    public Optional<BookEntity> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    @Override
    public List<BookEntity> findAll() {
        return new ArrayList<>(books.values());
    }
}
