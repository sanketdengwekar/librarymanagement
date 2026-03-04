package service;

import entity.BookEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationService {

    private Map<String, List<Observer>> reservations = new HashMap<>();

    public void reserveBook(String isbn, Observer observer) {
        reservations.computeIfAbsent(isbn, k -> new ArrayList<>()).add(observer);
    }

    public void notifyObservers(String isbn, BookEntity book) {
        if (reservations.containsKey(isbn)) {
            for (Observer observer : reservations.get(isbn)) {
                observer.update(book);
            }
        }
    }
}
