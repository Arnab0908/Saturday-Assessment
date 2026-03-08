package org.example.dao;

import org.example.entity.Order;
import jakarta.persistence.EntityManager;

public class OrderDAOImpl implements OrderDAO {

    private EntityManager em;

    public OrderDAOImpl(EntityManager em) {
        this.em = em;
    }

    // Update Order
    @Override
    public void updateOrder(Order order) {

        em.getTransaction().begin();
        em.merge(order);
        em.getTransaction().commit();

        System.out.println("Order updated");
    }

    // Fetch Order by ID
    @Override
    public Order getOrderById(int id) {

        return em.find(Order.class, id);
    }
}
