package com.gym.repository;

import java.sql.SQLException;
import java.util.List;

public interface CrudRepository<T> {

    void save(T entity) throws SQLException;

    List<T> findAll() throws SQLException;

    void deleteById(int id) throws SQLException;
}
