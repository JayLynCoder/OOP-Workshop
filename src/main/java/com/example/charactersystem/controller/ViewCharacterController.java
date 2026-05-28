package com.example.charactersystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import com.example.charactersystem.model.Character;


public class ViewCharacterController {
    @FXML private Label nameLabel;
    @FXML private Label fandomLabel;
    @FXML private Label birthdayLabel;
    @FXML private Label statusLabel;
    @FXML private Label funfactLabel;



    public void setCharacter(Character character) {
        nameLabel.setText("Name: " + character.getName());
        fandomLabel.setText("Fandom: " + character.getFandom());
        birthdayLabel.setText("Birthday: " + character.getBirthday());
        statusLabel.setText("Status: " + character.getStatus());
        funfactLabel.setText("Funfact: " + character.getFunfact());
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) nameLabel.getScene().getWindow();
        stage.close();
    }
}

