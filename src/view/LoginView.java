package view;

public class LoginView {

    public String getTitle() {
        return "BANKING SYSTEM LOGIN";
    }

    public String getUsernamePrompt() {
        return "Username (or First Name)";
    }

    public String getPasswordPrompt() {
        return "Password (or Phone Number)";
    }

    public String getHintText() {
        return "Admin Login: admin / 1234";
    }

    public void showLoginResult(boolean success) {
        if (success) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Username or Password");
        }
    }

    public void display() {
        System.out.println("========== LOGIN ==========");
        System.out.println("Username:");
        System.out.println("Password:");
    }
}