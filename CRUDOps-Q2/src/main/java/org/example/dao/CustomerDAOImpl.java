package org.example.dao;

import org.example.entity.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {

    private EntityManager em;

    public CustomerDAOImpl(EntityManager em) {
        this.em = em;
    }

    // Insert Customer with Order
    @Override
    public void insertCustomer(Customer customer) {

        em.getTransaction().begin();
        em.persist(customer);
        em.getTransaction().commit();

        System.out.println("Customer inserted successfully");
    }

    // Update Customer
    @Override
    public void updateCustomer(Customer customer) {

        em.getTransaction().begin();
        em.merge(customer);
        em.getTransaction().commit();

        System.out.println("Customer updated");
    }

    // Delete Customer
    @Override
    public void deleteCustomer(int id) {

        em.getTransaction().begin();

        Customer customer = em.find(Customer.class, id);

        if(customer != null){
            em.remove(customer);
            System.out.println("Customer deleted");
        }

        em.getTransaction().commit();
    }

    // Fetch Customer by ID
    @Override
    public Customer getCustomerById(int id) {

        return em.find(Customer.class, id);
    }

    // Fetch All Customers
    @Override
    public List<Customer> getAllCustomers() {

        TypedQuery<Customer> query =
                em.createQuery("SELECT c FROM Customer c", Customer.class);

        return query.getResultList();
    }
}