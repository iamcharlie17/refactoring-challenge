package edu.iutcs.cr.repository;

import java.util.Set;

public interface Repository<T> {
    Set<T> findAll();

    void saveAll(Set<T> items);

    void add(T item);

    void remove(T item);
}
