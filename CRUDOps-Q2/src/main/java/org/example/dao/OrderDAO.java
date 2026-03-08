package org.example.dao;

import org.example.entity.Order;

public interface OrderDAO {

    void updateOrder(Order order);

    Order getOrderById(int id);
}