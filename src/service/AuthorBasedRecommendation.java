package service;

import entity.BookEntity;
import entity.PatronEntity;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthorBasedRecommendation implements RecommendationStrategy {

    @Override
    public List<BookEntity> recommend(PatronEntity patron, List<BookEntity> allBooks) {
        Set<String> favoriteAuthors = patron.getBorrowingHistory()
                .stream()
                .map(BookEntity::getAuthor)
                .collect(Collectors.toSet());

        return allBooks.stream()
                .filter(book -> favoriteAuthors.contains(book.getAuthor()))
                .toList();
    }
}
