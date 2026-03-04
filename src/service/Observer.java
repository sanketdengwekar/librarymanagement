package service;

import entity.BookEntity;

public interface Observer {

    void update(BookEntity book);

}
