package view;

import controller.AccountController;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Transaction;

public class TransactionGUI {

    private final AccountController accountController = new AccountController();
    private TableView<Transaction> transactionTable;

    public VBox getView() {
        Label title = new Label("TRANSACTIONS HISTORY");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField accountFilterField = new TextField();
        accountFilterField.setPromptText("Filter by Account No (e.g. S001)");
        accountFilterField.setPrefWidth(220);

        Button filterBtn = new Button("Filter");
        Button showAllBtn = new Button("Show All / Refresh");

        transactionTable = new TableView<>();
        transactionTable.setPrefHeight(360);

        TableColumn<Transaction, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        colId.setPrefWidth(70);

        TableColumn<Transaction, String> colAccount = new TableColumn<>("Account No");
        colAccount.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        colAccount.setPrefWidth(140);

        TableColumn<Transaction, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("transactionType"));
        colType.setPrefWidth(160);

        TableColumn<Transaction, Double> colAmount = new TableColumn<>("Amount (BWP)");
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colAmount.setPrefWidth(140);

        TableColumn<Transaction, String> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("transactionDate"));
        colDate.setPrefWidth(160);

        transactionTable.getColumns().addAll(colId, colAccount, colType, colAmount, colDate);

        filterBtn.setOnAction(e -> {
            String accNum = accountFilterField.getText().trim();
            if (accNum.isEmpty()) {
                refresh();
            } else {
                transactionTable.setItems(FXCollections.observableArrayList(
                        accountController.getTransactionsByAccount(accNum)
                ));
            }
        });

        showAllBtn.setOnAction(e -> {
            accountFilterField.clear();
            refresh();
        });

        HBox filterBar = new HBox(10, accountFilterField, filterBtn, showAllBtn);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(title, filterBar, transactionTable);

        refresh();
        return root;
    }

    public void refresh() {
        if (transactionTable != null) {
            transactionTable.setItems(FXCollections.observableArrayList(accountController.getAllTransactions()));
        }
    }
}
