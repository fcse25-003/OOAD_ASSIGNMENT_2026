package controller;

import dao.AccountDAO;
import dao.TransactionDAO;
import model.Account;
import model.ChequeAccount;
import model.Customer;
import model.InvestmentAccount;
import model.SavingsAccount;
import model.Transaction;

import java.util.List;

public class AccountController {

    private final AccountDAO accountDAO = new AccountDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    public Account openAccount(String accountNumber,
                               String accountType,
                               double initialBalance,
                               String branch,
                               Customer customer,
                               String companyName,
                               String companyAddress) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account Number is required.");
        }
        if (branch == null || branch.trim().isEmpty()) {
            throw new IllegalArgumentException("Branch is required.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Please select a registered customer.");
        }

        String accNum = accountNumber.trim();
        if (accountDAO.findByAccountNumber(accNum) != null) {
            throw new IllegalArgumentException("Account number '" + accNum + "' already exists.");
        }

        Account account;
        if ("Savings".equalsIgnoreCase(accountType)) {
            if (initialBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            account = new SavingsAccount(accNum, initialBalance, branch.trim(), customer);
        } else if ("Investment".equalsIgnoreCase(accountType)) {
            account = new InvestmentAccount(accNum, initialBalance, branch.trim(), customer);
        } else if ("Cheque".equalsIgnoreCase(accountType)) {
            account = new ChequeAccount(accNum, initialBalance, branch.trim(), customer, companyName, companyAddress);
        } else {
            throw new IllegalArgumentException("Invalid account type selected.");
        }

        accountDAO.save(account);
        if (initialBalance > 0) {
            transactionDAO.saveTransaction(accNum, initialBalance, "Opening Deposit");
        }
        return account;
    }

    public void deposit(Account account, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Please select an account first.");
        }
        account.deposit(amount);
        accountDAO.update(account);
        transactionDAO.saveTransaction(account.getAccountNumber(), amount, "Deposit");
        System.out.println("Deposit Processed");
    }

    public void withdraw(Account account, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Please select an account first.");
        }
        account.withdraw(amount);
        accountDAO.update(account);
        transactionDAO.saveTransaction(account.getAccountNumber(), amount, "Withdrawal");
        System.out.println("Withdrawal Processed");
    }

    public double applyInterest(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Please select an account first.");
        }

        double before = account.getBalance();
        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).applyInterest();
        } else if (account instanceof InvestmentAccount) {
            ((InvestmentAccount) account).applyInterest();
        } else {
            throw new IllegalArgumentException("Cheque Account does not earn interest.");
        }

        double interestAdded = account.getBalance() - before;
        accountDAO.update(account);
        if (interestAdded > 0) {
            transactionDAO.saveTransaction(account.getAccountNumber(), interestAdded, "Interest");
        }
        return interestAdded;
    }

    public double checkBalance(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Please select an account first.");
        }
        System.out.println("Balance: " + account.getBalance());
        return account.getBalance();
    }

    public List<Account> getAllAccounts() {
        return accountDAO.findAll();
    }

    public List<Transaction> getAllTransactions() {
        return transactionDAO.findAll();
    }

    public List<Transaction> getTransactionsByAccount(String accountNumber) {
        return transactionDAO.findByAccountNumber(accountNumber);
    }
}
