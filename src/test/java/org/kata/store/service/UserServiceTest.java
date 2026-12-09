package org.kata.store.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/*
 * TODO: Tests unitarios de UserService con Mockito.
 *
 * El UserRepository es una dependencia: aquí se sustituye por un mock, nunca por la implementación real.
 *
 * Ideas de tests:
 *   - shouldSaveNewUser                      -> verify(userRepository).save(...)
 *   - shouldRejectUserWithDuplicatedId       -> stub: when(...).thenReturn(true) + assertThrows
 *   - shouldNotSaveUserWithDuplicatedId      -> verify(userRepository, never()).save(any())
 *
 * Pista: puedes crear los mocks con mock(UserRepository.class) o con
 * @ExtendWith(MockitoExtension.class) y @Mock.
 */
class UserServiceTest {

    private static final long USER_ID = 1L;
    private static final String DUPLICATED_USER_MESSAGE = "Ya existe un usuario con el id 1";

    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserService userService = new UserService(userRepository);
    private final User user = new User(USER_ID, "Sara", "Vallina Cuervo");

    @Test
    @DisplayName("Mock: al dar de alta un usuario nuevo, el servicio en el repositorio")
    void shouldSaveNewUser(){
        // Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(false);

        // Act
        userService.register(user);

        //Assert
        verify(userRepository).save(user);
    }


    @Test
    @DisplayName("Stub: si ya existe un usuario con ese id, no se puede dar de alta")
    void shouldRejectUserWithDuplicatedId(){
        // Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(true);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> userService.register(user));

        // Assert
        assertEquals(DUPLICATED_USER_MESSAGE, exception.getMessage());
    }
    @Test
    @DisplayName("Mock: si el id está repetido, el usuario no se guarda")
    void shouldNotSaveUserWithDuplicatedId(){
        // Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(true);
        // Act
        assertThrows(IllegalArgumentException.class, () -> userService.register(user));

        // Assert
        verify(userRepository, never()).save(any());
    }
}
