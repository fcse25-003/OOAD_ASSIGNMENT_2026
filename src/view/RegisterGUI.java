package view;

import controller.CustomerController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Customer;

public class RegisterGUI {

    private final RegisterView registerView = new RegisterView();
    private final CustomerController customerController = new CustomerController();

    public VBox getView(Runnable onRegistered, Runnable onBack, String backButtonText) {
        Label title = new Label(registerView.getTitle());
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField firstName = new TextField();
        firstName.setPromptText(registerView.getFirstNamePrompt());
        firstName.setMaxWidth(300);

        TextField surname = new TextField();
        surname.setPromptText(registerView.getSurnamePrompt());
        surname.setMaxWidth(300);

        TextField address = new TextField();
        address.setPromptText(registerView.getAddressPrompt());
        address.setMaxWidth(300);

        TextField phone = new TextField();
        phone.setPromptText(registerView.getPhonePrompt());
        phone.setMaxWidth(300);

        Label statusLabel = new Label();

        Button registerButton = new Button("Register");
        Button backButton = new Button(backButtonText);

        registerButton.setOnAction(e -> {
            try {
                Customer saved = customerController.registerCustomer(
                        firstName.getText(),
                        surname.getText(),
                        address.getText(),
                        phone.getText()
                );

                firstName.clear();
                surname.clear();
                address.clear();
                phone.clear();

                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Customer registered! ID: " + saved.getCustomerId());

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Registration Successful");
                alert.setHeaderText(null);
                alert.setContentText("Customer " + saved.getFirstName() + " " + saved.getSurname() +
                        " has been saved to the database (ID: " + saved.getCustomerId() + ").");
                alert.showAndWait();

                if (onRegistered != null) {
                    onRegistered.run();
                }
            } catch (Exception ex) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText(ex.getMessage());
            }
        });

        backButton.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        HBox buttons = new HBox(10, registerButton, backButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(10);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
                title,
                firstName,
                surname,
                address,
                phone,
                buttons,
                statusLabel
        );

        return root;
    }
}