package org.kata.store.domain;

import java.math.BigDecimal;

/*
 * TODO: Pedido de la tienda.
 *
 * Datos: id de pedido, id de usuario, estado (OrderStatus) y precio.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Un pedido nuevo empieza en estado DRAFT.
 *   - El precio tiene que ser mayor que 0.
 *   - Cambia de estado siguiendo el flujo descrito en OrderStatus.
 *
 * Pista: para el precio, piensa en los casos límite (0, negativo, decimales).
 * Un @ParameterizedTest te ahorra repetir tests casi iguales.
 */
public class Order {

    private final long id;
    private final long userId;
    private final BigDecimal price;
    private OrderStatus status;

    public Order(long id, long userId, BigDecimal price) {
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException(("El precio tiene que ser mayor que 0"));
        }
        this.id = id;
        this.userId = userId;
        this.price = price;
        this.status = OrderStatus.DRAFT;
    }

    public long getId() {
        return id;
    }
    public long getUserId(){
        return userId;
    }
    public BigDecimal getPrice(){
        return price;
    }
    public OrderStatus getStatus(){
        return status;
    }
}
