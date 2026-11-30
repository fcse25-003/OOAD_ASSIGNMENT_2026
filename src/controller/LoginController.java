package controller;

import dao.CustomerDAO;
import model.Customer;

import java.util.List;

public class LoginController {

    private final CustomerDAO customerDAO = new CustomerDAO();

    public boolean login(String username, String password) {
        if (username == null || password == null) {
            System.out.println("Invalid Username or Password");
            return false;
        }

        String user = username.trim();
        String pass = password.trim();

        if (user.equals("admin") && pass.equals("1234")) {
            System.out.println("Login Successful");
            return true;
        }

        // Also allow registered customers to log in using First Name + Phone Number
        List<Customer> customers = customerDAO.findAll();
        for (Customer c : customers) {
            if (c.getFirstName() != null && c.getPhoneNumber() != null
                    && c.getFirstName().equalsIgnoreCase(user)
                    && c.getPhoneNumber().equals(pass)) {
                c.login();
                return true;
            }
        }

        System.out.println("Invalid Username or Password");
        return false;
    }
}
