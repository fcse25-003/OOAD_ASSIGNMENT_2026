package view;

public class RegisterView {

    public String getTitle() {
        return "CUSTOMER REGISTRATION";
    }

    public String getFirstNamePrompt() {
        return "First Name";
    }

    public String getSurnamePrompt() {
        return "Surname";
    }

    public String getAddressPrompt() {
        return "Address";
    }

    public String getPhonePrompt() {
        return "Phone Number";
    }

    public void display() {
        System.out.println("========== CUSTOMER REGISTRATION ==========");
        System.out.println("Enter First Name");
        System.out.println("Enter Surname");
        System.out.println("Enter Address");
        System.out.println("Enter Phone Number");
    }
}