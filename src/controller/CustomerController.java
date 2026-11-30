package controller;

import dao.CustomerDAO;
import model.Customer;

import java.util.List;

public class CustomerController {

    private final CustomerDAO customerDAO = new CustomerDAO();

    public Customer registerCustomer(String firstName, String surname, String address, String phoneNumber) {
        if (firstName == null || firstName.trim().isEmpty()
                || surname == null || surname.trim().isEmpty()
                || address == null || address.trim().isEmpty()
                || phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Please fill in First Name, Surname, Address, and Phone Number.");
        }

        Customer customer = new Customer(
                firstName.trim(),
                surname.trim(),
                address.trim(),
                phoneNumber.trim()
        );
        registerCustomer(customer);
        return customer;
    }

    public void registerCustomer(Customer customer) {
        customer.register();
        customerDAO.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.findAll();
    }

    public void loginCustomer(Customer customer) {
        customer.login();
    }
}