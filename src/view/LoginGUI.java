package view;

import controller.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class LoginGUI {

    private final LoginView loginView = new LoginView();
    private final LoginController loginController = new LoginController();

    public VBox getView(Runnable onLoginSuccess, Runnable onGoToRegister) {
        Label title = new Label(loginView.getTitle());
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label hint = new Label(loginView.getHintText());
        hint.setStyle("-fx-text-fill: #555555;");

        TextField username = new TextField();
        username.setPromptText(loginView.getUsernamePrompt());
        username.setMaxWidth(280);

        PasswordField password = new PasswordField();
        password.setPromptText(loginView.getPasswordPrompt());
        password.setMaxWidth(280);

        Label messageLabel = new Label();

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register New Customer");

        loginButton.setOnAction(e -> {
            boolean success = loginController.login(username.getText(), password.getText());
            loginView.showLoginResult(success);

            if (success) {
                messageLabel.setText("");
                username.clear();
                password.clear();
                onLoginSuccess.run();
            } else {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Invalid Username or Password.");
            }
        });

        registerButton.setOnAction(e -> onGoToRegister.run());

        HBox buttons = new HBox(10, loginButton, registerButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(12);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
                title,
                hint,
                username,
                password,
                buttons,
                messageLabel
        );

        return root;
    }
}