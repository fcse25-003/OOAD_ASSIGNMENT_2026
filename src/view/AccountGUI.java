package view;

import controller.AccountController;
import controller.CustomerController;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Account;
import model.Customer;

public class AccountGUI {

    private final AccountView accountView = new AccountView();
    private final AccountController accountController = new AccountController();
    private final CustomerController customerController = new CustomerController();

    private ComboBox<Customer> customerBox;
    private TableView<Account> accountTable;

    public VBox getView() {
        Label title = new Label(accountView.getTitle());
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // --- Open New Account Form ---
        customerBox = new ComboBox<>();
        customerBox.setPromptText("Select Customer");
        customerBox.setPrefWidth(220);

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Savings", "Investment", "Cheque");
        typeBox.setValue("Savings");
        typeBox.setPrefWidth(150);

        TextField accountNumberField = new TextField();
        accountNumberField.setPromptText("e.g. S001");

        TextField branchField = new TextField();
        branchField.setPromptText("e.g. Gaborone Branch");

        TextField initialBalanceField = new TextField();
        initialBalanceField.setPromptText("Opening Balance (BWP)");

        TextField companyNameField = new TextField();
        companyNameField.setPromptText("Company Name (Cheque)");

        TextField companyAddressField = new TextField();
        companyAddressField.setPromptText("Company Address (Cheque)");

        Label ruleLabel = new Label(accountController.getRuleSummary(typeBox.getValue()));
        ruleLabel.setStyle("-fx-text-fill: #333333; -fx-font-size: 12px;");

        // Enable company fields only for accounts that require company details
        boolean initialRequiresCompany = accountController.requiresCompanyDetails(typeBox.getValue());
        companyNameField.setDisable(!initialRequiresCompany);
        companyAddressField.setDisable(!initialRequiresCompany);

        typeBox.setOnAction(e -> {
            String selectedType = typeBox.getValue();
            ruleLabel.setText(accountController.getRuleSummary(selectedType));
            boolean requiresCompany = accountController.requiresCompanyDetails(selectedType);
            companyNameField.setDisable(!requiresCompany);
            companyAddressField.setDisable(!requiresCompany);
            if (!requiresCompany) {
                companyNameField.clear();
                companyAddressField.clear();
            }
        });

        Button openAccountButton = new Button("Open Account");
        openAccountButton.setOnAction(e -> {
            try {
                double openingBalance = Double.parseDouble(initialBalanceField.getText().trim());
                accountController.openAccount(
                        accountNumberField.getText(),
                        typeBox.getValue(),
                        openingBalance,
                        branchField.getText(),
                        customerBox.getValue(),
                        companyNameField.getText(),
                        companyAddressField.getText()
                );

                accountNumberField.clear();
                branchField.clear();
                initialBalanceField.clear();
                companyNameField.clear();
                companyAddressField.clear();
                refresh();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Account opened and saved to database.");
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid number for Opening Balance.");
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Account Rule Error", ex.getMessage());
            }
        });

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(8);
        formGrid.add(new Label("Customer:"), 0, 0);
        formGrid.add(customerBox, 1, 0);
        formGrid.add(new Label("Account Type:"), 2, 0);
        formGrid.add(typeBox, 3, 0);

        formGrid.add(new Label("Account No:"), 0, 1);
        formGrid.add(accountNumberField, 1, 1);
        formGrid.add(new Label("Branch:"), 2, 1);
        formGrid.add(branchField, 3, 1);

        formGrid.add(new Label("Opening Balance:"), 0, 2);
        formGrid.add(initialBalanceField, 1, 2);
        formGrid.add(new Label("Company Name:"), 2, 2);
        formGrid.add(companyNameField, 3, 2);

        formGrid.add(new Label("Company Address:"), 0, 3);
        formGrid.add(companyAddressField, 1, 3);
        formGrid.add(openAccountButton, 3, 3);

        // --- Accounts Table ---
        accountTable = new TableView<>();
        accountTable.setPrefHeight(230);

        TableColumn<Account, String> colNum = new TableColumn<>("Account No");
        colNum.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        colNum.setPrefWidth(95);

        TableColumn<Account, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        colType.setPrefWidth(90);

        TableColumn<Account, String> colCustomer = new TableColumn<>("Customer");
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colCustomer.setPrefWidth(150);

        TableColumn<Account, String> colBranch = new TableColumn<>("Branch");
        colBranch.setCellValueFactory(new PropertyValueFactory<>("branch"));
        colBranch.setPrefWidth(120);

        TableColumn<Account, Double> colBalance = new TableColumn<>("Balance (BWP)");
        colBalance.setCellValueFactory(new PropertyValueFactory<>("balance"));
        colBalance.setPrefWidth(115);

        TableColumn<Account, String> colCompany = new TableColumn<>("Employer (Cheque)");
        colCompany.setCellValueFactory(new PropertyValueFactory<>("companyInfo"));
        colCompany.setPrefWidth(180);

        accountTable.getColumns().addAll(colNum, colType, colCustomer, colBranch, colBalance, colCompany);

        // --- Account Operations (from AccountView) ---
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (BWP)");
        amountField.setPrefWidth(130);

        Button depositBtn = new Button(accountView.getDepositLabel());
        Button withdrawBtn = new Button(accountView.getWithdrawLabel());
        Button interestBtn = new Button(accountView.getInterestLabel());
        Button balanceBtn = new Button(accountView.getBalanceLabel());
        Button refreshBtn = new Button("Refresh");

        depositBtn.setOnAction(e -> {
            Account selected = accountTable.getSelectionModel().getSelectedItem();
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                accountController.deposit(selected, amount);
                amountField.clear();
                refresh();
                showAlert(Alert.AlertType.INFORMATION, "Deposit Successful",
                        "New balance for " + selected.getAccountNumber() + ": BWP " + String.format("%.2f", selected.getBalance()));
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid deposit amount.");
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Deposit Error", ex.getMessage());
            }
        });

        withdrawBtn.setOnAction(e -> {
            Account selected = accountTable.getSelectionModel().getSelectedItem();
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                accountController.withdraw(selected, amount);
                amountField.clear();
                refresh();
                showAlert(Alert.AlertType.INFORMATION, "Withdrawal Successful",
                        "New balance for " + selected.getAccountNumber() + ": BWP " + String.format("%.2f", selected.getBalance()));
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid withdrawal amount.");
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Withdrawal Error", ex.getMessage());
            }
        });

        interestBtn.setOnAction(e -> {
            Account selected = accountTable.getSelectionModel().getSelectedItem();
            try {
                double added = accountController.applyInterest(selected);
                refresh();
                showAlert(Alert.AlertType.INFORMATION, "Interest Applied",
                        "Interest added: BWP " + String.format("%.2f", added) +
                        "\nNew balance: BWP " + String.format("%.2f", selected.getBalance()));
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Interest Error", ex.getMessage());
            }
        });

        balanceBtn.setOnAction(e -> {
            Account selected = accountTable.getSelectionModel().getSelectedItem();
            try {
                double bal = accountController.checkBalance(selected);
                showAlert(Alert.AlertType.INFORMATION, "Account Balance",
                        "Account: " + selected.getAccountNumber() + " (" + selected.getAccountType() + ")\n" +
                        "Balance: BWP " + String.format("%.2f", bal));
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Balance Error", ex.getMessage());
            }
        });

        refreshBtn.setOnAction(e -> refresh());

        HBox actionBar = new HBox(10, amountField, depositBtn, withdrawBtn, interestBtn, balanceBtn, refreshBtn);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
                title,
                formGrid,
                ruleLabel,
                accountTable,
                actionBar
        );

        refresh();
        return root;
    }

    public void refresh() {
        if (customerBox != null) {
            customerBox.setItems(FXCollections.observableArrayList(customerController.getAllCustomers()));
        }
        if (accountTable != null) {
            accountTable.setItems(FXCollections.observableArrayList(accountController.getAllAccounts()));
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}