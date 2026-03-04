package service;

import entity.BookEntity;

public class BookFactory {

    public static BookEntity createBook(String isbn, String title, String author, int year) {
        return new BookEntity(isbn, title, author, year);
    }
}
