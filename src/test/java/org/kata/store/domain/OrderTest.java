package org.kata.store.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


class OrderTest {
    private static final long ORDER_ID = 1L;
    private static final long USER_ID = 10L;
    private static final BigDecimal PRICE = new BigDecimal("49.99");
    private static final String INVALID_PRICE_MESSAGE = "El precio tiene que ser mayor que 0";
    private static final String DELIVERED_MESSAGE = "Un pedido entregado no puede cambiar de estado";

    private Order order;
    @BeforeEach
    void setUp(){
        order = new Order(ORDER_ID, USER_ID, PRICE);
    }
    @Test
    @DisplayName("Un pedido nuevo empieza en estado DRAFT")
    void shouldStartInDraftStatus(){
        //Arrange
        Order order = new Order(ORDER_ID, USER_ID, PRICE);

        // Act
        OrderStatus status = order.getStatus();

        //Assert
        assertEquals(OrderStatus.DRAFT, status);
    }

    @Test
    @DisplayName("Un pedido guarda su id, el id del usuario y el precio")
    void shouldKeepIdUserAndPrice(){
        // Arrange
        BigDecimal price = PRICE;
        //Act
        Order order = new Order(ORDER_ID, USER_ID, price);

        //Assert
        assertAll(()-> assertEquals(ORDER_ID,order.getId()),
                ()-> assertEquals(USER_ID, order.getUserId()),
                ()-> assertEquals(price, order.getPrice()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-0.01"})
    @DisplayName("No se puede crear un pedido con precio menor o igual que 0")
    void shouldRejectPriceLowerOrEqualThanZero(String invalidPrice){
        //Arrange
        BigDecimal price = new BigDecimal(invalidPrice);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Order(ORDER_ID, USER_ID, price));

        // Assert
        assertEquals(INVALID_PRICE_MESSAGE, exception.getMessage());
    }
    @Test
    @DisplayName("No se puede crear un pedido sin precio")
    void shouldRejectNullPrice(){
        //Arrange
        BigDecimal price = null;
        //Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Order(ORDER_ID, USER_ID, price));

        // Assert
        assertEquals(INVALID_PRICE_MESSAGE, exception.getMessage());
    }

    @Test
    @DisplayName("Un pedido pasa de DRAFT a PROCESSED")
    void shouldMoveFromDraftToProcessed(){
        // Arrange: el pedido nuevo se crea en setup
        //Act
        order.changeStatusTo(OrderStatus.PROCESSED);
        // assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test
    @DisplayName("Un pedido recorre todos los estados hasta DELIVERED")
    void shouldMoveThroughAllStatusesUntilDelivered(){
        // Arrange
        order.changeStatusTo(OrderStatus.PROCESSED);
        order.changeStatusTo(OrderStatus.DISPATCHED);

        //Act
        order.changeStatusTo(OrderStatus.DELIVERED);
        //Assert
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }
    @Test
    @DisplayName("Un pedido no puede saltarse un estado")
    void shouldNotSkipFromDraftToDispatched(){
        // Arrange: el pedido nuevo se crea en setup
        //ACt
        IllegalStateException exception =
                assertThrows(IllegalStateException.class, ()-> order.changeStatusTo(OrderStatus.DISPATCHED));
        //Assert
        assertAll(() -> assertEquals("No se puede pasar de DRAFT a DISPATCHED", exception.getMessage()),
                () -> assertEquals(OrderStatus.DRAFT, order.getStatus()));
    }

    @Test
    @DisplayName("Un pedido no puede volver a un estado anterior")
    void shouldNotGoBackFromProcessedToDraft(){
        //Arrange
        order.changeStatusTo(OrderStatus.PROCESSED);

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> order.changeStatusTo(OrderStatus.DRAFT));

        //Assert
        assertAll(() -> assertEquals("No se puede pasar de PROCESSED a DRAFT", exception.getMessage()),
                ()-> assertEquals(OrderStatus.PROCESSED, order.getStatus()));
    }

    @Test
    @DisplayName("Un pedido entregado no puede cambiar de estado")
    void shouldNotChangeStatusWhenDelivered(){
        //Arrange
        order.changeStatusTo(OrderStatus.PROCESSED);
        order.changeStatusTo(OrderStatus.DISPATCHED);
        order.changeStatusTo(OrderStatus.DELIVERED);

        //Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> order.changeStatusTo(OrderStatus.DELIVERED));
        //Assert
        assertEquals(DELIVERED_MESSAGE, exception.getMessage());
    }

}
