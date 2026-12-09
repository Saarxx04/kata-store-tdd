package org.kata.store.domain;

import java.math.BigDecimal;


public class Order {

    private static final String INVALID_PRICE_MESSAGE = "El precio tiene que ser mayor que 0";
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
     * Camvia el estado del pedido al siguiente flujo
     * DRAFT -> PROCESSED -> DISPATCHED -> DELIVERED
     *
     * @param newStatus estado al que se quiere pasar el pedido
     */
    public void changeStatusTo(OrderStatus newStatus) {
        if (status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Un pedido entregado no puede cambiar de estado");
        }
        OrderStatus next;
        if (status == OrderStatus.DRAFT) {
            next = OrderStatus.PROCESSED;
        } else if (status == OrderStatus.PROCESSED) {
            next = OrderStatus.DISPATCHED;
        } else {
            next = OrderStatus.DELIVERED;
        }
        if (newStatus != next) {
            throw new IllegalStateException("No se puede pasar de " + status + " a " + newStatus);
        }
        status = newStatus;
    }

    private static BigDecimal requirePositive(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(INVALID_PRICE_MESSAGE);
        }
        return price;
    }


}
