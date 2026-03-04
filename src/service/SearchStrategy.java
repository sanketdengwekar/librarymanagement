package service;

import entity.BookEntity;

import java.util.List;

public interface SearchStrategy {
    List<BookEntity> search(List<BookEntity> books, String query);
}
