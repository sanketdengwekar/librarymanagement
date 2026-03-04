package service;

import entity.BookEntity;

public class Patron implements Observer {

    @Override
    public void update(BookEntity book) {
        System.out.println("Notification: Book available - " + book.getTitle());
    }
}
