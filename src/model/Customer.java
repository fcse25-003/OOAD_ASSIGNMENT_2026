package model;

public class Customer {
    private int customerId;
    private String firstName;
    private String surname;
    private String address;
    private String phoneNumber;

    public Customer(String firstName, String surname, String address, String phoneNumber) {
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public Customer(int customerId, String firstName, String surname, String address, String phoneNumber) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    public String getAdress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void register() {
        System.out.println("Customer registered successfully");
    }

    public void login() {
        System.out.println("Customer logged in successfully");
    }

    @Override
    public String toString() {
        return customerId + " - " + firstName + " " + surname;
    }
}
