package se.iths.connie.mongodb.dao;

import java.util.List;

public interface MovieDAO<T> {

    void insert(String title, int year);

    List<T> findAll();

    T findByTitle(String title);

    void update(String title, int year);

    void delete(String title);

}
