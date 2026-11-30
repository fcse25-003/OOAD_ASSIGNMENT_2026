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

    public String getRuleSummary(String accountType) {
        if ("Savings".equalsIgnoreCase(accountType)) {
            return "Savings Account: Deposits allowed | Withdrawals NOT allowed | 0.05% interest";
        } else if ("Investment".equalsIgnoreCase(accountType)) {
            return "Investment Account: Minimum opening balance BWP 500 | Withdrawals allowed | 5% interest";
        } else if ("Cheque".equalsIgnoreCase(accountType)) {
            return "Cheque Account: Requires Company Name & Address | Deposits & Withdrawals allowed";
        }
        return "";
    }

    public void display() {
        System.out.println(" ACCOUNT MENU ");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. View Balance");
        System.out.println("4. Exit");
    }
}