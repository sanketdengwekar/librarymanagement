package service;

import entity.BookEntity;

import java.util.List;

public class AuthorSearchStrategy implements SearchStrategy {
    @Override
    public List<BookEntity> search(List<BookEntity> books, String query) {
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}
