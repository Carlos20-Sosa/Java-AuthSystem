package org.carlossosa.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.carlossosa.dao.Conexion;

public class NewUserController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void registrarUsuario() {
        String usuario = txtUsuario.getText().trim();
        String contraseña = txtPassword.getText().trim();

        if (usuario.isEmpty() || contraseña.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios.");
            return;
        }

        try (Connection conn = Conexion.getConnection()) {
            String sql = "INSERT INTO usuario (usuario, contraseña) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, contraseña);
            stmt.executeUpdate();

            mostrarAlerta("Éxito", "Usuario registrado correctamente.");
            txtUsuario.clear();
            txtPassword.clear();
        } catch (SQLException e) {
            mostrarAlerta("Error", "No se pudo registrar el usuario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
