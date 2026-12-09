package org.kata.store.service;

import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;

import java.math.BigDecimal;


public class OrderService {

    private static final String UNKNOWN_USER_MESSAGE = "No existe ningún usuario con el id %d";
    private static final String UNKNOWN_ORDER_MESSAGE = "No existe ningún pedido con el id %d";

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderService(UserRepository userRepository, OrderRepository orderRepository){
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    public Order createOrder(long orderId, long userId, BigDecimal price){
        if(!userRepository.existsById(userId)){
            throw new IllegalArgumentException(String.format(UNKNOWN_USER_MESSAGE, userId));
        }
        Order order = new Order(orderId, userId, price);
        orderRepository.save(order);
        return order;
    }
    public void changeOrderStatus(long orderId, OrderStatus newStatus){
        Order order = orderRepository.findById(orderId);
        if(order == null){
            throw new IllegalArgumentException(String.format(UNKNOWN_ORDER_MESSAGE, orderId));
        }
        order.changeStatusTo(newStatus);
    }
}
