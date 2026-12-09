package org.kata.store.repository;

import org.kata.store.domain.Order;
import java.util.HashMap;
import java.util.Map;
public class InMemoryOrderRepository  implements OrderRepository{
    private final Map<Long, Order> orders = new HashMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Order findById(long id) {
        return orders.get(id);
    }
}
