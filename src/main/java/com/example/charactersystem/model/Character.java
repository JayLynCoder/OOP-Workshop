package com.example.charactersystem.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;

public class Character {
    private final IntegerProperty id;
    private final StringProperty name;
    private final StringProperty fandom;
    private final StringProperty birthday;
    private final StringProperty status;
    private final StringProperty funfact;

    public Character(int id, String name, String fandom, String birthday, String status, String funfact) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.fandom = new SimpleStringProperty(fandom);
        this.birthday = new SimpleStringProperty(birthday);
        this.status = new SimpleStringProperty(status);
        this.funfact = new SimpleStringProperty(funfact);
    }

    // --- id ---
    public int getId() { return id.get(); }
    public void setId(int value) { id.set(value); }
    public IntegerProperty idProperty() { return id; }

    // --- name ---
    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value); }
    public StringProperty nameProperty() { return name; }

    // --- fandom ---
    public String getFandom() { return fandom.get(); }
    public void setFandom(String value) { fandom.set(value); }
    public StringProperty fandomProperty() { return fandom; }

    // --- birthday ---
    public String getBirthday() { return birthday.get(); }
    public void setBirthday(String value) { birthday.set(value); }
    public StringProperty birthdayProperty() { return birthday; }

    // --- status ---
    public String getStatus() { return status.get(); }
    public void setStatus(String value) { status.set(value); }
    public StringProperty statusProperty() { return status; }

    // --- funfact ---
    public String getFunfact() { return funfact.get(); }
    public void setFunfact(String value) { funfact.set(value); }
    public StringProperty funfactProperty() { return funfact; }
}
