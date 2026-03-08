package org.example;



import org.example.dao.CustomerDAOImpl;
import org.example.dao.OrderDAOImpl;
import org.example.entity.Customer;
import org.example.entity.Order;

import jakarta.persistence.*;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = HibernateUtil.getEntityManagerFactory();

        EntityManager em = emf.createEntityManager();

        CustomerDAOImpl customerDAO = new CustomerDAOImpl(em);
        OrderDAOImpl orderDAO = new OrderDAOImpl(em);

        // Insert Customer + Order
        Order order = new Order();
        order.setOrderNumber("ORD100");
        order.setProductName("Mobile");
        order.setQuantity(2);
        order.setPrice(40000);
        order.setOrderDate(LocalDate.now());

        Customer customer = new Customer();
        customer.setCustomerName("Arnab");
        customer.setEmail("arnab0208220@gmail.com");
        customer.setGender("Male");
        customer.setPhone(9876543210L);
        customer.setRegistrationDate(LocalDate.now());

        customer.setOrder(order);
        order.setCustomer(customer);

        customerDAO.insertCustomer(customer);

        // Fetch Customer
        Customer c = customerDAO.getCustomerById(1);
        System.out.println("Customer Name: " + c.getCustomerName());

        // Fetch All Customers
        List<Customer> customers = customerDAO.getAllCustomers();

        for(Customer cust : customers){
            System.out.println(cust.getCustomerName());
        }

        // Update Order
        Order fetchedOrder = orderDAO.getOrderById(1);
        fetchedOrder.setPrice(45000);

        orderDAO.updateOrder(fetchedOrder);

        em.close();
        emf.close();
    }

    public static class HibernateUtil {

        private static EntityManagerFactory emf;

        public static EntityManagerFactory getEntityManagerFactory() {
            if (emf == null) {
                emf = buildEntityManagerFactory();
            }
            return emf;
        }

        private static EntityManagerFactory buildEntityManagerFactory() {
            Properties props = new Properties();


            try (InputStream input = HibernateUtil.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties")) {

                if (input == null) {
                    throw new RuntimeException("db.properties not found in classpath. " +
                            "Copy db.properties.example to db.properties and fill in your values.");
                }
                props.load(input);

            } catch (IOException e) {
                throw new RuntimeException("Failed to load db.properties", e);
            }
            Map<String, String> overrides = new HashMap<>();
            overrides.put("jakarta.persistence.jdbc.driver",   props.getProperty("db.driver"));
            overrides.put("jakarta.persistence.jdbc.url",      props.getProperty("db.url"));
            overrides.put("jakarta.persistence.jdbc.user",     props.getProperty("db.user"));
            overrides.put("jakarta.persistence.jdbc.password", props.getProperty("db.password"));
            overrides.put("hibernate.dialect",                 props.getProperty("db.dialect"));

            return Persistence.createEntityManagerFactory("customerPU", overrides);
        }

        public static void shutdown() {
            if (emf != null) emf.close();
        }
    }
}