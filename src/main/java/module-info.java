module com.example.charactersystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.charactersystem to javafx.fxml;
    opens com.example.charactersystem.controller to javafx.fxml;
    opens com.example.charactersystem.model to javafx.fxml;

    exports com.example.charactersystem;
}