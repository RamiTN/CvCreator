package controller;

import dao.UserDAO;
import model.User;
import service.AuthService;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
public class UserController {

    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private final AuthService authService = new AuthService();
    private final UserDAO userDAO = new UserDAO();

    @FXML
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            statusLabel.setText("All fields are required!");
            return;
        }

        User newUser = new User(username, email, password);

        boolean registered = authService.register(newUser);
        if (registered) {
            statusLabel.setText("Registration successful!");
        } else {
            statusLabel.setText("Registration failed. Username/email may exist.");
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Username and password required!");
            return;
        }

        User user = authService.login(username, password);
        if (user != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/cv_creation.fxml"));
                Parent root = loader.load();
                
                CVController cvController = loader.getController();
                cvController.setCurrentUser(user);
                
                Stage stage = (Stage) statusLabel.getScene().getWindow();
                stage.setScene(new Scene(root, 600, 400));
            } catch (IOException e) {
                e.printStackTrace();
                statusLabel.setText("Error loading CV page!");
            }
        } else {
            statusLabel.setText("Invalid username or password.");
        }
    }
}