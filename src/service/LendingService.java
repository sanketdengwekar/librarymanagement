package service;

import Repository.BookRepository;
import entity.BookEntity;
import entity.PatronEntity;

import java.util.Optional;
import java.util.logging.Logger;

public class LendingService {


    private final BookRepository bookRepository;
    private final Logger logger = Logger.getLogger(LendingService.class.getName());

    public LendingService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public boolean checkoutBook(String isbn, PatronEntity patron) {
        Optional<BookEntity> optionalBook = bookRepository.findByIsbn(isbn);

        if (optionalBook.isPresent()) {
            BookEntity book = optionalBook.get();
            if (book.isAvailable()) {
                book.setAvailable(false);
                patron.addToHistory(book);
                logger.info("Book checked out: " + book.getTitle());
                return true;
            }
        }

        logger.warning("Checkout failed for ISBN: " + isbn);
        return false;
    }

    public void returnBook(String isbn) {
        bookRepository.findByIsbn(isbn)
                .ifPresent(book -> {
                    book.setAvailable(true);
                    logger.info("Book returned: " + book.getTitle());
                });
    }
}
