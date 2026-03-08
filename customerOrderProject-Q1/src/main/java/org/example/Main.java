package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.




import org.example.Customer;
import org.example.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = HibernateUtil.getEntityManagerFactory();

        EntityManager em = emf.createEntityManager();

        try {

            // Create Order
            Order order = new Order();
            order.setOrderNumber("ORD101");
            order.setProductName("Laptop");
            order.setQuantity(1);
            order.setPrice(65000);
            order.setOrderDate(LocalDate.now());

            // Create Customer
            Customer customer = new Customer();
            customer.setCustomerName("Arnab");
            customer.setEmail("arnab02909@gmail.com");
            customer.setGender("Male");
            customer.setPhone(9876543210L);
            customer.setRegistrationDate(LocalDate.now());

            // One-to-One relation
            customer.setOrder(order);
            order.setCustomer(customer);

            // Persist Data
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();

            System.out.println("Customer and Order inserted successfully!");

            // Fetch Customer
            Customer fetchedCustomer = em.find(Customer.class, 1);

            System.out.println("\nFetched Customer:");
            System.out.println("Name: " + fetchedCustomer.getCustomerName());
            System.out.println("Email: " + fetchedCustomer.getEmail());

            Order fetchedOrder = fetchedCustomer.getOrder();

            System.out.println("Order Product: " + fetchedOrder.getProductName());
            System.out.println("Order Price: " + fetchedOrder.getPrice());

        }
        finally {
            em.close();
            emf.close();
        }
    }
}