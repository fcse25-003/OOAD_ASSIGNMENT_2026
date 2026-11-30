package view;

import controller.AccountController;
import controller.CustomerController;
import database.DBConnection;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Account;
import model.Customer;

import java.util.List;

public class DashboardGUI {

    private final CustomerController customerController = new CustomerController();
    private final AccountController accountController = new AccountController();

    private Label customersCountLabel;
    private Label accountsCountLabel;
    private Label totalBalanceLabel;
    private Label dbModeLabel;

    public VBox getView(Runnable goToCustomers,
                        Runnable goToRegister,
                        Runnable goToAccounts,
                        Runnable goToTransactions) {

        Label title = new Label("BANKING DASHBOARD");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        customersCountLabel = new Label("Total Customers: 0");
        accountsCountLabel = new Label("Total Accounts: 0");
        totalBalanceLabel = new Label("Total Balance: BWP 0.00");
        dbModeLabel = new Label("Database: " + DBConnection.getDatabaseMode());
        dbModeLabel.setStyle("-fx-text-fill: #555555;");

        VBox summaryBox = new VBox(8, customersCountLabel, accountsCountLabel, totalBalanceLabel, dbModeLabel);
        summaryBox.setPadding(new Insets(15));
        summaryBox.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-color: #f9f9f9;");
        summaryBox.setMaxWidth(450);

        Button customersBtn = new Button("View Customers");
        Button registerBtn = new Button("Register Customer");
        Button accountsBtn = new Button("Manage Accounts");
        Button transactionsBtn = new Button("View Transactions");
        Button refreshBtn = new Button("Refresh Summary");

        customersBtn.setOnAction(e -> goToCustomers.run());
        registerBtn.setOnAction(e -> goToRegister.run());
        accountsBtn.setOnAction(e -> goToAccounts.run());
        transactionsBtn.setOnAction(e -> goToTransactions.run());
        refreshBtn.setOnAction(e -> refresh());

        HBox buttonsRow = new HBox(10, customersBtn, registerBtn, accountsBtn, transactionsBtn);
        buttonsRow.setAlignment(Pos.CENTER);

        VBox root = new VBox(18);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(title, summaryBox, buttonsRow, refreshBtn);

        refresh();
        return root;
    }

    public void refresh() {
        List<Customer> customers = customerController.getAllCustomers();
        List<Account> accounts = accountController.getAllAccounts();

        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }

        if (customersCountLabel != null) {
            customersCountLabel.setText("Total Registered Customers: " + customers.size());
        }
        if (accountsCountLabel != null) {
            accountsCountLabel.setText("Total Accounts: " + accounts.size());
        }
        if (totalBalanceLabel != null) {
            totalBalanceLabel.setText("Total Balance Across All Accounts: BWP " + String.format("%.2f", total));
        }
        if (dbModeLabel != null) {
            dbModeLabel.setText("Database: " + DBConnection.getDatabaseMode());
        }
    }
}
