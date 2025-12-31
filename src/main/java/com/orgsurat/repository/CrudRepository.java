package com.orgsurat.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {
    void create(T data) throws Exception;
    List<T> findAll() throws Exception;
    Optional<T> findById(int id) throws Exception;
    void update(T data) throws Exception;
    void delete(int id) throws Exception;
}
