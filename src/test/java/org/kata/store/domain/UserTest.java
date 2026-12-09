package org.kata.store.domain;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private static final long ID = 1L;
    private static final String NAME = "Sara";
    private static final String SURNAME = "Vallina Cuervo";

    @Test
    @DisplayName ("Se crea un usuario con id, nombre y apellidos")
    void shouldCreateUserWithIdNameAndSurname(){
        //Arrange
        long id = ID;
        // Act
        User user = new User(id, NAME, SURNAME);

        //Assert
        assertAll( () -> assertEquals(id, user.getId()),
                () -> assertEquals(NAME, user.getName()),
                () -> assertEquals(SURNAME, user.getSurname()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("No se puede crear un usuario con el nombre vacío o en blanco")
    void shouldRejectEmptyOrBlankName(String invalidName){
        //Arrange
        String surname = SURNAME;

        //Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(ID, invalidName, surname));

        //Assert
        assertEquals("El nombre es obligatorio", exception.getMessage());
    }

    @Test
    @DisplayName("No se puede crear un usuario con el nombre nulo")
    void shouldRejectNullName(){
        //Arrange
        String surname = SURNAME;

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(ID, null, surname));
        // Assert
        assertEquals("El nombre es obligatorio", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("No se puede crear un usuario con los apellidos vacíos o en blanco")
    void shouldRejectEmptyOrBlankSurname(String invalidSurname){
        //Arrange
        String name = NAME;
        //Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(ID, name, invalidSurname));
        //Assert
        assertEquals("Los apellidos son obligatorios",exception.getMessage());
    }

    @Test
    @DisplayName("No se puede crear un usuario con los apellidos nulos")
    void shouldRejectNullSurname(){
        //Arrange
        String name = NAME;
        //Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(ID, name, null));
        //Assert
        assertEquals("Los apellidos son obligatorios", exception.getMessage());
    }

}
