package org.kata.store.domain;

import java.math.BigDecimal;


public class Order {

    private static final String INVALID_PRICE_MESSAGE = "El precio tiene que ser mayor que 0";
    private static final String DELIVERED_MESSAGE = "Un pedido entregado no puede cambiar de estado";
    private static final String INVALID_TRANSITION_MESSAGE = "No se puede pasar de %s a %s";
    private final long id;
    private final long userId;
    private final BigDecimal price;
    private OrderStatus status;

    public Order(long id, long userId, BigDecimal price) {

        this.id = id;
        this.userId = userId;
        this.price = requirePositive(price);
        this.status = OrderStatus.DRAFT;
    }

    public long getId() {
        return id;
    }

    public long getUserId() {
        return userId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Cambia el estado del pedido al siguiente flujo
     * DRAFT -> PROCESSED -> DISPATCHED -> DELIVERED
     *
     * @param newStatus estado al que se quiere pasar el pedido
     * @throws IllegalStateException si se intenta saltar un estado, retroceder o cambiar un pedido ya entregado
     */
    public void changeStatusTo(OrderStatus newStatus) {
        if (nextStatus() != newStatus) {
            throw new IllegalStateException(String.format(INVALID_TRANSITION_MESSAGE, status, newStatus));
        }

        status = newStatus;
    }

    private OrderStatus nextStatus() {
        if (status == OrderStatus.DRAFT) {
            return OrderStatus.PROCESSED;
        }
        if (status == OrderStatus.PROCESSED) {
            return OrderStatus.DISPATCHED;
        }
        if (status == OrderStatus.DISPATCHED) {
            return OrderStatus.DELIVERED;
        }
        throw new IllegalStateException(DELIVERED_MESSAGE);
    }

    private static BigDecimal requirePositive(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(INVALID_PRICE_MESSAGE);
        }
        return price;
    }


}
