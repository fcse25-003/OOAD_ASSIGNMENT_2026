package model;

public abstract class Account implements AccountOps {

    private String accountNumber;
    protected double balance;
    private String branch;
    private Customer customer;

    public Account(String accountNumber,
                   double balance,
                   String branch,
                   Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.customer = customer;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0.");
        }
        balance += amount;
        System.out.println("Deposit successful");
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBranch() {
        return branch;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getCustomerName() {
        if (customer == null) {
            return "";
        }
        return customer.getFirstName() + " " + customer.getSurname();
    }

    public abstract String getAccountType();

    public abstract double applyInterest();

    public abstract String getRuleSummary();

    public boolean requiresCompanyDetails() {
        return false;
    }

    public static String getRuleSummary(String accountType) {
        if ("Savings".equalsIgnoreCase(accountType)) {
            return SavingsAccount.RULE_SUMMARY;
        } else if ("Investment".equalsIgnoreCase(accountType)) {
            return InvestmentAccount.RULE_SUMMARY;
        } else if ("Cheque".equalsIgnoreCase(accountType)) {
            return ChequeAccount.RULE_SUMMARY;
        }
        return "";
    }

    public static boolean requiresCompanyDetails(String accountType) {
        return "Cheque".equalsIgnoreCase(accountType);
    }

    public String getCompanyInfo() {
        return "-";
    }
}