package model.DAO.customer;

import model.Customer;

import java.util.List;

public interface CustomerDAO {

    void saveCustomer(Customer customer);

    List<Customer> listCustomers();

    Customer getCustomerByEmail(String email);

    List<Customer> listPremiumCustomers();

    List<Customer> listStdCustomers();
}
