package service;

import Repository.BookRepository;
import Repository.InMemoryBookRepository;

public class LibraryBranch {

    private String branchId;
    private String location;
    private BookRepository bookRepository;

    public LibraryBranch(String branchId, String location) {
        this.branchId = branchId;
        this.location = location;
        this.bookRepository = new InMemoryBookRepository();
    }

    public void transferBook(String isbn, LibraryBranch targetBranch) {
        bookRepository.findByIsbn(isbn).ifPresent(book -> {
            bookRepository.remove(isbn);
            targetBranch.getBookRepository().add(book);
        });
    }

    public BookRepository getBookRepository() {
        return bookRepository;
    }
}
