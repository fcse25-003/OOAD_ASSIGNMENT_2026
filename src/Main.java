import database.DBConnection;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import view.AccountGUI;
import view.CustomerGUI;
import view.DashboardGUI;
import view.LoginGUI;
import view.RegisterGUI;
import view.TransactionGUI;

public class Main extends Application {

    private BorderPane mainLayout;
    private HBox navBar;

    private final LoginGUI loginGUI = new LoginGUI();
    private final RegisterGUI registerGUI = new RegisterGUI();
    private final DashboardGUI dashboardGUI = new DashboardGUI();
    private final CustomerGUI customerGUI = new CustomerGUI();
    private final AccountGUI accountGUI = new AccountGUI();
    private final TransactionGUI transactionGUI = new TransactionGUI();

    private VBox loginPane;
    private VBox registerFromLoginPane;
    private VBox registerFromAppPane;
    private VBox dashboardPane;
    private VBox customersPane;
    private VBox accountsPane;
    private VBox transactionsPane;

    @Override
    public void start(Stage stage) {
        DBConnection.initializeDatabase();

        mainLayout = new BorderPane();

        // Build top navigation bar (shown after login)
        Button dashBtn = new Button("Dashboard");
        Button custBtn = new Button("Customers");
        Button regBtn = new Button("Register Customer");
        Button accBtn = new Button("Accounts");
        Button txBtn = new Button("Transactions");
        Button logoutBtn = new Button("Logout");

        dashBtn.setOnAction(e -> showDashboard());
        custBtn.setOnAction(e -> showCustomers());
        regBtn.setOnAction(e -> showRegisterFromApp());
        accBtn.setOnAction(e -> showAccounts());
        txBtn.setOnAction(e -> showTransactions());
        logoutBtn.setOnAction(e -> showLogin());

        navBar = new HBox(10, dashBtn, custBtn, regBtn, accBtn, txBtn, logoutBtn);
        navBar.setPadding(new Insets(12));
        navBar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cccccc; -fx-border-width: 0 0 1 0;");

        // Build all screens inside the same single window
        loginPane = loginGUI.getView(this::showDashboard, this::showRegisterFromLogin);
        registerFromLoginPane = registerGUI.getView(this::showLogin, this::showLogin, "Back to Login");
        registerFromAppPane = registerGUI.getView(this::showCustomers, this::showDashboard, "Back to Dashboard");
        dashboardPane = dashboardGUI.getView(this::showCustomers, this::showRegisterFromApp, this::showAccounts, this::showTransactions);
        customersPane = customerGUI.getView(this::showRegisterFromApp);
        accountsPane = accountGUI.getView();
        transactionsPane = transactionGUI.getView();

        showLogin();

        Scene scene = new Scene(mainLayout, 860, 620);
        stage.setTitle("Banking System");
        stage.setScene(scene);
        stage.show();
    }

    private void showLogin() {
        mainLayout.setTop(null);
        mainLayout.setCenter(loginPane);
    }

    private void showRegisterFromLogin() {
        mainLayout.setTop(null);
        mainLayout.setCenter(registerFromLoginPane);
    }

    private void showRegisterFromApp() {
        mainLayout.setTop(navBar);
        mainLayout.setCenter(registerFromAppPane);
    }

    private void showDashboard() {
        dashboardGUI.refresh();
        mainLayout.setTop(navBar);
        mainLayout.setCenter(dashboardPane);
    }

    private void showCustomers() {
        customerGUI.refresh();
        mainLayout.setTop(navBar);
        mainLayout.setCenter(customersPane);
    }

    private void showAccounts() {
        accountGUI.refresh();
        mainLayout.setTop(navBar);
        mainLayout.setCenter(accountsPane);
    }

    private void showTransactions() {
        transactionGUI.refresh();
        mainLayout.setTop(navBar);
        mainLayout.setCenter(transactionsPane);
    }

    public static void main(String[] args) {
        launch(args);
    }
}