package org.example.dao;

import org.example.entity.Customer;
import java.util.List;

public interface CustomerDAO {

    void insertCustomer(Customer customer);

    void updateCustomer(Customer customer);

    void deleteCustomer(int id);

    Customer getCustomerById(int id);

    List<Customer> getAllCustomers();
}