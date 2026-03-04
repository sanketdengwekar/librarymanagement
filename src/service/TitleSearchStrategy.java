package service;

import entity.BookEntity;

import java.util.List;

public class TitleSearchStrategy implements SearchStrategy {

    @Override
    public List<BookEntity> search(List<BookEntity> books, String query) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}
