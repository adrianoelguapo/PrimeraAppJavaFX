package com.akadoblee.demo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddRapperController {
    @FXML
    private TextField akaField;
    
    @FXML
    private TextField realNameField;
    
    @FXML
    private TextField albumField;
    
    @FXML
    private TextField songField;
    
    @FXML
    private Button addButton;

    @FXML
    private Label homeLabel;

    @FXML
    private Label favoritesLabel;

    @FXML
    private Label searchRapperLabel;

    @FXML
    private void handleAddRapper() {
        String aka = akaField.getText().trim();
        String realName = realNameField.getText().trim();
        String album = albumField.getText().trim();
        String song = songField.getText().trim();

        if (aka.isEmpty() || realName.isEmpty() || album.isEmpty() || song.isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Todos los campos son obligatorios");
            alert.showAndWait();
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO rappers (aka, real_name, most_streamed_album, most_streamed_song) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, aka);
            pstmt.setString(2, realName);
            pstmt.setString(3, album);
            pstmt.setString(4, song);
            pstmt.executeUpdate();

            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Éxito");
            alert.setHeaderText(null);
            alert.setContentText("Rapero añadido correctamente");
            alert.showAndWait();

            akaField.clear();
            realNameField.clear();
            albumField.clear();
            songField.clear();

        } catch (SQLException e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Error al añadir el rapero: " + e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        addButton.setOnAction(event -> handleAddRapper());
        homeLabel.setOnMouseClicked(event -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/akadoblee/demo/Main.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        searchRapperLabel.setOnMouseClicked(event -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/akadoblee/demo/SearchRapper.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        favoritesLabel.setOnMouseClicked(event -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/akadoblee/demo/Favorites.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}