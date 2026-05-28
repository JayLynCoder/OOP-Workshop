package com.example.charactersystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import com.example.charactersystem.model.Character;

public class EditCharacterController {
    @FXML private TextField nameField;
    @FXML private TextField fandomField;
    @FXML private TextField birthdayField;
    @FXML private TextField statusField;
    @FXML private TextArea funfactArea;

    private Character character;

    public void setCharacter(Character character) {
        this.character = character;
        nameField.setText(character.getName());
        fandomField.setText(character.getFandom());
        birthdayField.setText(character.getBirthday());
        statusField.setText(character.getStatus());
        funfactArea.setText(character.getFunfact());
    }

    @FXML
    private void handleSave() {
        character.setName(nameField.getText());
        character.setFandom(fandomField.getText());
        character.setBirthday(birthdayField.getText());
        character.setStatus(statusField.getText());
        character.setFunfact(funfactArea.getText());

        // close the window
        nameField.getScene().getWindow().hide();
    }

    @FXML
    private void handleCancel() {
        // just close without saving
        nameField.getScene().getWindow().hide();
    }
}
