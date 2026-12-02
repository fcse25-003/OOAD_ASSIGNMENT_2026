package view;

public class AccountView {

    public String getTitle() {
        return "ACCOUNT MANAGEMENT";
    }

    public String getDepositLabel() {
        return "Deposit";
    }

    public String getWithdrawLabel() {
        return "Withdraw";
    }

    public String getBalanceLabel() {
        return "View Balance";
    }

    public String getInterestLabel() {
        return "Apply Interest";
    }

    public void display() {
        System.out.println(" ACCOUNT MENU ");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. View Balance");
        System.out.println("4. Exit");
    }
}