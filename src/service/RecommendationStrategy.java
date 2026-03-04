package service;

import entity.BookEntity;
import entity.PatronEntity;

import java.util.List;

public interface RecommendationStrategy {

    List<BookEntity> recommend(PatronEntity patron, List<BookEntity> allBooks);

}
