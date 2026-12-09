package org.kata.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.kata.store.domain.OrderStatus;
import org.kata.store.domain.User;
import org.kata.store.repository.InMemoryUserRepository;
import org.kata.store.repository.InMemoryOrderRepository;
import org.kata.store.service.OrderService;
import org.kata.store.service.UserService;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderRegistryIT {
    private static final long USER_ID = 1L;
    private static final long ORDER_ID = 100L;
    private static final BigDecimal PRICE = new BigDecimal("25.50");

    private static final String NAME = "Sara";
    private static final String SURNAME = "Vallina Cuervo";
    private static final String DUPLICATED_USER_MESSAGE = "Ya existe un usuario con el id 1";

    private InMemoryOrderRepository orderRepository;
    private UserService userService;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        InMemoryUserRepository userRepository = new InMemoryUserRepository();
        orderRepository = new InMemoryOrderRepository();
        userService = new UserService(userRepository);
        orderService = new OrderService(userRepository, orderRepository);

    }

    @Test
    @DisplayName("Flujo completo con piezas reales: alta de usuario, pedido y avance hasta DELIVERED")
    void shouldRegisterUserCreateOrderAndDeliverIt() {
        // Arrange
        userService.register(new User(USER_ID, NAME, SURNAME));
        orderService.createOrder(ORDER_ID, USER_ID, PRICE);

        // Act
        orderService.changeOrderStatus(ORDER_ID, OrderStatus.PROCESSED);
        orderService.changeOrderStatus(ORDER_ID, OrderStatus.DISPATCHED);
        orderService.changeOrderStatus(ORDER_ID, OrderStatus.DELIVERED);

        // Assert
        assertEquals(OrderStatus.DELIVERED, orderRepository.findById(ORDER_ID).getStatus());

    }

    @Test
    @DisplayName("Con piezas reales, no se pueden dar de alta dos usuarios con el mismo id")
    void shouldNotRegisterTwoUsersWithSameId() {
        // Arrange
        userService.register(new User(USER_ID, NAME, SURNAME));
        User duplicatedUser = new User(USER_ID, "Ana", "García Sánchez");

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> userService.register(duplicatedUser));

        // Assert
        assertEquals(DUPLICATED_USER_MESSAGE, exception.getMessage());
    }

}
