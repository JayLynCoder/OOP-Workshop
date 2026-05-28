package com.example.charactersystem.controller;

import com.example.charactersystem.config.DatabaseConfig;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            showAlert("Please enter username and password.");
            return;
        }

        if (validateLogin(user, pass)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/charactersystem/CharacterSystem.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Character Management System");
                stage.setScene(new Scene(root));
                stage.show();

                Stage loginStage = (Stage) usernameField.getScene().getWindow();
                loginStage.close();
            } catch (Exception e) {
                showAlert("Error loading main window: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            showAlert("Invalid username or password.");
        }
    }

    private boolean validateLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // returns true if a matching user is found
        } catch (SQLException e) {
            showAlert("DB Error: " + e.getMessage());
            return false;
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}