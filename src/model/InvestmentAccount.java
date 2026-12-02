package model;

public class InvestmentAccount extends Account {

    public static final String RULE_SUMMARY =
            "Investment Account: Minimum opening balance BWP 500 | Withdrawals allowed | 5% interest";
    private static final double INTEREST_RATE = 0.05;

    public InvestmentAccount(String accountNumber,
                             double balance,
                             String branch,
                             Customer customer) {
        this(accountNumber, balance, branch, customer, true);
    }

    public InvestmentAccount(String accountNumber,
                             double balance,
                             String branch,
                             Customer customer,
                             boolean validateOpeningBalance) {

        super(accountNumber, balance, branch, customer);

        if (validateOpeningBalance && balance < 500) {
            System.out.println("Minimum opening balance is BWP 500.");
            throw new IllegalArgumentException("Minimum opening balance for Investment Account is BWP 500.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
        }
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient funds.");
            throw new IllegalArgumentException("Insufficient funds.");
        }
    }

    @Override
    public double applyInterest() {
        double interest = balance * INTEREST_RATE;
        balance = balance + interest;
        System.out.println("Investment interest added.");
        return interest;
    }

    @Override
    public String getRuleSummary() {
        return RULE_SUMMARY;
    }

    @Override
    public String getAccountType() {
        return "Investment";
    }
}