package org.carlossosa.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.carlossosa.dao.Conexion;

public class CambiarContraseñaController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPasswordActual;

    @FXML
    private PasswordField txtPasswordNueva;

    @FXML
    private void cambiarContraseña() {
        String usuario = txtUsuario.getText().trim();
        String passwordActual = txtPasswordActual.getText().trim();
        String passwordNueva = txtPasswordNueva.getText().trim();

        if (usuario.isEmpty() || passwordActual.isEmpty() || passwordNueva.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios.");
            return;
        }

        try (Connection conn = Conexion.getConnection()) {
            String checkSql = "SELECT * FROM usuario WHERE usuario = ? AND contraseña = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, usuario);
            checkStmt.setString(2, passwordActual);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                String updateSql = "UPDATE usuario SET contraseña = ? WHERE usuario = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setString(1, passwordNueva);
                updateStmt.setString(2, usuario);
                updateStmt.executeUpdate();

                mostrarAlerta("Éxito", "Contraseña cambiada correctamente.");
                txtUsuario.clear();
                txtPasswordActual.clear();
                txtPasswordNueva.clear();
            } else {
                mostrarAlerta("Error", "Usuario o contraseña actual incorrectos.");
            }
        } catch (SQLException e) {
            mostrarAlerta("Error", "No se pudo cambiar la contraseña: " + e.getMessage());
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
