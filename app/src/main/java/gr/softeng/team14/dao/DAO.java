package gr.softeng.team14.dao;

import java.util.List;

public interface DAO<T> {
    void save(T entity);
    void delete(T entity);
    List<T> findAll();
}