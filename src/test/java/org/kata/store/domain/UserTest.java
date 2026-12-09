package org.kata.store.domain;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;

/*
 *
 *
 * Ideas de tests:
 *   - shouldCreateUserWithIdNameAndSurname
 *   - shouldRejectEmptyName
 *   - shouldRejectNullSurname
 *
 * Pista: assertThrows(...) te devuelve la excepción, así puedes comprobar también su mensaje.
 */
class UserTest {

    @Test
    @DisplayName ("Se crea un usuario con id, nombre y apellidos")
    void shouldCreateUserWithIdNameAndSurname(){
        //Arrange
        long id = 1L;
        String name = "Sara";
        String surname = "Vallina Cuervo";

        // Act
        User user = new User(id, name, surname);

        //Assert
        assertAll( () -> assertEquals(id, user.getId()), () -> assertEquals(name, user.getName()),
                () -> assertEquals(surname, user.getSurname()));
    }
}
