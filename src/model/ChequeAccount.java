package model;

public class ChequeAccount extends Account {

    public static final String RULE_SUMMARY =
            "Cheque Account: Requires Company Name & Address | Deposits & Withdrawals allowed";

    private String companyName;
    private String companyAddress;

    public ChequeAccount(String accountNumber,
                         double balance,
                         String branch,
                         Customer customer,
                         String companyName,
                         String companyAddress) {

        super(accountNumber, balance, branch, customer);

        if (companyName == null || companyName.trim().isEmpty()
                || companyAddress == null || companyAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Company Name and Company Address are required for a Cheque Account.");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.companyName = companyName.trim();
        this.companyAddress = companyAddress.trim();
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
        throw new IllegalArgumentException("Cheque Account does not earn interest.");
    }

    @Override
    public String getRuleSummary() {
        return RULE_SUMMARY;
    }

    @Override
    public boolean requiresCompanyDetails() {
        return true;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    @Override
    public String getAccountType() {
        return "Cheque";
    }

    @Override
    public String getCompanyInfo() {
        return companyName + " (" + companyAddress + ")";
    }
}
