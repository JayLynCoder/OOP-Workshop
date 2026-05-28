package com.example.charactersystem;

import com.example.charactersystem.config.DatabaseConfig;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.Statement;

/*Good day po Miss, from BSIT 2-1 po
* but attended the workshop event on May 23, 8:00am-12:00pm
* */

public class CharacterSystemApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        initDatabase();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/charactersystem/Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    private void initDatabase() {
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    user_id INT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(50) UNIQUE NOT NULL,
                    password VARCHAR(100) NOT NULL
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS characters (
                    character_id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100),
                    fandom VARCHAR(100),
                    birthday VARCHAR(50),
                    status VARCHAR(50),
                    funfact TEXT
                )
            """);

            stmt.execute("""
                MERGE INTO users (username, password)
                KEY(username)
                VALUES ('admin', 'admin123')
            """);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}