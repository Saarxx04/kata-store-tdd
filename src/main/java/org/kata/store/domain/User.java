package org.kata.store.domain;


public class User {

    private static final String NAME_REQUIRED_MESSAGE = "El nombre es obligatorio";
    private static final String SURNAME_REQUIRED_MESSAGE = "Los apellidos son obligatorios";

    private final long id;
    private final String name;
    private final String surname;

    public User(long id, String name, String surname) {

        this.id = id;
        this.name = requireText(name, NAME_REQUIRED_MESSAGE);
        this.surname = requireText(surname, SURNAME_REQUIRED_MESSAGE);
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    private static String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

}
