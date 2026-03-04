import Repository.BookRepository;
import Repository.InMemoryBookRepository;
import entity.BookEntity;
import entity.PatronEntity;
import service.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Initialize repository
        BookRepository bookRepository = new InMemoryBookRepository();

        // Create books using Factory
        BookEntity book1 = BookFactory.createBook("ISBN001", "Clean Code", "Robert Martin", 2008);
        BookEntity book2 = BookFactory.createBook("ISBN002", "Effective Java", "Joshua Bloch", 2018);
        BookEntity book3 = BookFactory.createBook("ISBN003", "Clean Architecture", "Robert Martin", 2017);

        // Add books to repository
        bookRepository.add(book1);
        bookRepository.add(book2);
        bookRepository.add(book3);

        System.out.println("=== All Books ===");
        bookRepository.findAll().forEach(b ->
                System.out.println(b.getTitle())
        );

        // Search using Strategy Pattern
        SearchStrategy titleSearch = new TitleSearchStrategy();
        List<BookEntity> searchResults = titleSearch.search(bookRepository.findAll(), "Clean");

        System.out.println("\n=== Search Results (Title: Clean) ===");
        searchResults.forEach(b ->
                System.out.println(b.getTitle())
        );

        // Create Patron
        PatronEntity patron = new PatronEntity("P001", "Alice", "alice@email.com");

        // Lending Service
        LendingService lendingService = new LendingService(bookRepository);

        System.out.println("\n=== Checkout Book ===");
        boolean success = lendingService.checkoutBook("ISBN001", patron);
        System.out.println("Checkout successful: " + success);

        System.out.println("\n=== Borrowing History ===");
        patron.getBorrowingHistory().forEach(b ->
                System.out.println(b.getTitle())
        );

        // Reservation System (Observer Pattern)
        ReservationService reservationService = new ReservationService();
        reservationService.reserveBook("ISBN001",  patron);

        System.out.println("\n=== Return Book ===");
        lendingService.returnBook("ISBN001");

        // Notify reserved patrons
        reservationService.notifyObservers("ISBN001", book1);

        // Recommendation System
        RecommendationStrategy recommendationStrategy = new AuthorBasedRecommendation();
        List<BookEntity> recommendations = recommendationStrategy.recommend(
                patron,
                bookRepository.findAll()
        );

        System.out.println("\n=== Recommended Books ===");
        recommendations.forEach(b ->
                System.out.println(b.getTitle())
        );

        System.out.println("\n=== System Execution Completed ===");
    }
}