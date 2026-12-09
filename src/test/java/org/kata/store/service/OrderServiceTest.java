package org.kata.store.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kata.store.domain.OrderStatus;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;
import org.kata.store.domain.Order;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/*
 * TODO: Tests unitarios de OrderService con Mockito.
 *
 * UserRepository y OrderRepository son dependencias: se sustituyen por dobles de prueba.
 *
 * Ideas de tests:
 *   - shouldCreateOrderInDraftForExistingUser      -> stub del usuario existente + verify del save
 *   - shouldRejectOrderForUnknownUser              -> stub: existe = false + assertThrows
 *   - shouldNotSaveOrderWhenUserDoesNotExist       -> verify(orderRepository, never()).save(any())
 *   - shouldRejectOrderWithInvalidPrice
 *   - shouldAdvanceOrderToNextStatus
 *   - shouldRejectInvalidStatusTransition
 *
 * Recuerda la diferencia:
 *   - Stub: la dependencia devuelve un valor fijo y compruebas el resultado (estado).
 *   - Mock: compruebas con verify que el servicio llamó a la dependencia (comportamiento).
 */
class OrderServiceTest {
    private static final long ORDER_ID = 1L;
    private static final long USER_ID = 10L;
    private static final BigDecimal PRICE = new BigDecimal("49.99");
    private static final String UNKNOWN_USER_MESSAGE = "No existe ningún usuario con el id 10";
    private static final String UNKNOWN_ORDER_MESSAGE  = " No existe ningún pedido con el id 1";

    private final UserRepository userRepository = mock(UserRepository.class);
    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final OrderService orderService = new OrderService(userRepository, orderRepository);


    @Test
    @DisplayName("Mock: al crear un pedido para un usuario que existe, se guarda en estado DRAFT")
    void shouldCreateOrderInDraftForExistingUser(){
        // Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(true);
        // Act
        Order order = orderService.createOrder(ORDER_ID, USER_ID, PRICE);

        //Assert
        assertEquals(OrderStatus.DRAFT, order.getStatus());
        verify(orderRepository).save(order);
    }

    @Test
    @DisplayName("Stub: no se puede crear un pedido para un usuario que no existe")
    void shouldRejectOrderForUnknownUser(){
        //Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(false);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(ORDER_ID, USER_ID, PRICE));

        // Assert
        assertEquals(UNKNOWN_USER_MESSAGE, exception.getMessage());
    }

    @Test
    @DisplayName("Mock: si el usuario no existe, el pedido no se guarda")
    void shouldNotSaveOrderWhenUserDoesNotExist(){
        // Arrange
        when( userRepository.existsById(USER_ID)).thenReturn(false);
        //Act
        assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(ORDER_ID, USER_ID, PRICE));

        // Assert
        verify(orderRepository, never()).save(any());
    }
    @Test
    @DisplayName("Mock: si es el precio no es válido, el pedido no se guarda")
    void shouldNotSaveOrderWithInvalidPrice(){
        // Arrange
        when(userRepository.existsById(USER_ID)).thenReturn(true);

        // Act
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(ORDER_ID, USER_ID, BigDecimal.ZERO));

        // Assert
        verify(orderRepository, never()).save(any());

    }
    @Test
    @DisplayName("Stub: el servicio avaza un pedido existente al siguiente estado")
    void shouldAdvanceOrderToNextStatus(){
        // Arrange
        Order order = new Order(ORDER_ID, USER_ID, PRICE);
        when(orderRepository.findById(ORDER_ID)).thenReturn(order);

        // Act
        orderService.changeOrderStatus(ORDER_ID, OrderStatus.PROCESSED);

        // Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test
    @DisplayName("Stub: el servicio no permite saltarse un estado")
    void shouldRejectInvalidStatusTransition(){
        // Arrange
        Order order = new Order(ORDER_ID, USER_ID, PRICE);
        when(orderRepository.findById(ORDER_ID)).thenReturn(order);

        // Act
        assertThrows(IllegalStateException.class,
                () -> orderService.changeOrderStatus(ORDER_ID, OrderStatus.DISPATCHED));

        // Assert
        assertEquals(OrderStatus.DRAFT, order.getStatus());
    }

    @Test
    @DisplayName("Stub: no se puede cambiar el estado de un pedido que no existe")
    void shouldRejectStatusChangeForUnkownOrder(){
        // Arrange
        when(orderRepository.findById(ORDER_ID)).thenReturn(null);

        // Act
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> orderService.changeOrderStatus(ORDER_ID,OrderStatus.PROCESSED));
        // Assert
        assertEquals(UNKNOWN_ORDER_MESSAGE ,exception.getMessage());
    }
}
