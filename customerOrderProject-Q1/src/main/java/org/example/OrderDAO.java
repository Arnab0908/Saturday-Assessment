package org.example;

public interface OrderDAO {

    void updateOrder(Order order);

    Order getOrderById(int id);

}