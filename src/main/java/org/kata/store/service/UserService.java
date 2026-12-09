package org.kata.store.service;

import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;


public class UserService {
    private static final String DUPLICATED_USER_MESSAGE = "Ya existe un usuario con el id %d";
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void register(User user) {
        if (userRepository.existsById((user.getId()))) {
            throw new IllegalArgumentException(String.format(DUPLICATED_USER_MESSAGE, user.getId()));
        }
        userRepository.save(user);
    }
}
