package org.kata.store.repository;

import org.kata.store.domain.User;


public interface UserRepository {
    boolean existsById(long id);
    void save(User user);
}
