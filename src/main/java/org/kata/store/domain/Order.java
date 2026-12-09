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
    public Order(long id, long userId, BigDecimal price) {

    }

    public long getId() {
        return 0;
    }
    public long getUserId(){
        return 0;
    }
    public BigDecimal getPrice(){
        return null;
    }
    public OrderStatus getStatus(){
        return null;
    }
}
