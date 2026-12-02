package model;

public class SavingsAccount extends Account {

    public static final String RULE_SUMMARY =
            "Savings Account: Deposits allowed | Withdrawals NOT allowed | 0.05% interest";
    private static final double INTEREST_RATE = 0.0005;

    public SavingsAccount(String accountNumber,
                          double balance,
                          String branch,
                          Customer customer) {

        super(accountNumber, balance, branch, customer);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawals are not allowed from Savings Account.");
        throw new IllegalArgumentException("Withdrawals are not allowed from Savings Account.");
    }

    @Override
    public double applyInterest() {
        double interest = balance * INTEREST_RATE;
        balance = balance + interest;
        System.out.println("Savings interest added.");
        return interest;
    }

    @Override
    public String getRuleSummary() {
        return RULE_SUMMARY;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}