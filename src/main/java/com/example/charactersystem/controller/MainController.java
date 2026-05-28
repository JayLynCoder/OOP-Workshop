package com.example.charactersystem.controller;

import com.example.charactersystem.config.DatabaseConfig;
import com.example.charactersystem.model.Character;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class MainController {

    @FXML private TextField nameField;
    @FXML private TextField fandomField;
    @FXML private TextField birthdayField;
    @FXML private TextField statusField;
    @FXML private TextArea funfactArea;
    @FXML private TableView<Character> characterTable;
    @FXML private TableColumn<Character, String> nameColumn;
    @FXML private TableColumn<Character, String> fandomColumn;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(data -> data.getValue().nameProperty());
        fandomColumn.setCellValueFactory(data -> data.getValue().fandomProperty());
        loadCharacters();
    }

    @FXML
    private void handleAdd() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "INSERT INTO characters (name, fandom, birthday, status, funfact) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nameField.getText());
            stmt.setString(2, fandomField.getText());
            stmt.setString(3, birthdayField.getText());
            stmt.setString(4, statusField.getText());
            stmt.setString(5, funfactArea.getText());
            stmt.executeUpdate();
            loadCharacters();
            clearFields();
        } catch (SQLException e) {
            showAlert("Error adding character: " + e.getMessage());
        }
    }

    @FXML
    private void handleEdit() throws IOException {
        Character selected = characterTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a character to edit.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/charactersystem/EditCharacter.fxml"));
        Parent root = loader.load();

        EditCharacterController controller = loader.getController();
        controller.setCharacter(selected);

        Stage stage = new Stage();
        stage.setTitle("Edit Character");
        stage.setScene(new Scene(root));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();

        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "UPDATE characters SET name=?, fandom=?, birthday=?, status=?, funfact=? WHERE character_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, selected.getName());
            stmt.setString(2, selected.getFandom());
            stmt.setString(3, selected.getBirthday());
            stmt.setString(4, selected.getStatus());
            stmt.setString(5, selected.getFunfact());
            stmt.setInt(6, selected.getId());
            stmt.executeUpdate();
            loadCharacters();
        } catch (SQLException e) {
            showAlert("Error editing character: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Character selected = characterTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No character selected to delete.");
            return;
        }

        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "DELETE FROM characters WHERE character_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, selected.getId());
            stmt.executeUpdate();
            loadCharacters();
        } catch (SQLException e) {
            showAlert("Error deleting character: " + e.getMessage());
        }
    }

    @FXML
    private void handleView() throws IOException {
        Character selected = characterTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a character first.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/charactersystem/ViewCharacter.fxml"));
        Parent root = loader.load();

        ViewCharacterController controller = loader.getController();
        controller.setCharacter(selected);

        Stage stage = new Stage();
        stage.setTitle("View Character");
        stage.setScene(new Scene(root));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    private void loadCharacters() {
        characterTable.getItems().clear();
        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "SELECT * FROM characters";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Character c = new Character(
                        rs.getInt("character_id"),
                        rs.getString("name"),
                        rs.getString("fandom"),
                        rs.getString("birthday"),
                        rs.getString("status"),
                        rs.getString("funfact")
                );
                characterTable.getItems().add(c);
            }
        } catch (SQLException e) {
            showAlert("DB Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.clear();
        fandomField.clear();
        birthdayField.clear();
        statusField.clear();
        funfactArea.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}