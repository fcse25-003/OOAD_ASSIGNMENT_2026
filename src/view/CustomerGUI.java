package view;

import controller.CustomerController;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Customer;

public class CustomerGUI {

    private final CustomerController customerController = new CustomerController();
    private TableView<Customer> customerTable;

    public VBox getView(Runnable onRegisterCustomer) {
        Label title = new Label("REGISTERED CUSTOMERS");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        customerTable = new TableView<>();
        customerTable.setPrefHeight(360);

        TableColumn<Customer, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colId.setPrefWidth(60);

        TableColumn<Customer, String> colFirstName = new TableColumn<>("First Name");
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colFirstName.setPrefWidth(150);

        TableColumn<Customer, String> colSurname = new TableColumn<>("Surname");
        colSurname.setCellValueFactory(new PropertyValueFactory<>("surname"));
        colSurname.setPrefWidth(150);

        TableColumn<Customer, String> colAddress = new TableColumn<>("Address");
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colAddress.setPrefWidth(220);

        TableColumn<Customer, String> colPhone = new TableColumn<>("Phone Number");
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        colPhone.setPrefWidth(150);

        customerTable.getColumns().addAll(colId, colFirstName, colSurname, colAddress, colPhone);

        Button registerBtn = new Button("Register New Customer");
        Button refreshBtn = new Button("Refresh Table");

        registerBtn.setOnAction(e -> onRegisterCustomer.run());
        refreshBtn.setOnAction(e -> refresh());

        HBox actions = new HBox(10, registerBtn, refreshBtn);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(title, customerTable, actions);

        refresh();
        return root;
    }

    public void refresh() {
        if (customerTable != null) {
            customerTable.setItems(FXCollections.observableArrayList(customerController.getAllCustomers()));
        }
    }
}
