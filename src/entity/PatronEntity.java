package entity;

import service.Observer;

import java.util.ArrayList;
import java.util.List;

public class PatronEntity implements Observer {
    private final String id;
    private String name;
    private String email;
    private List<BookEntity> borrowingHistory = new ArrayList<>();


    @Override
    public void update(BookEntity book) {
        System.out.println("Notification sent to " + name +
                ": Book available - " + book.getTitle());
    }

    public PatronEntity(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void addToHistory(BookEntity book) {
        borrowingHistory.add(book);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<BookEntity> getBorrowingHistory() {
        return borrowingHistory;
    }

    public void setBorrowingHistory(List<BookEntity> borrowingHistory) {
        this.borrowingHistory = borrowingHistory;
    }
}
