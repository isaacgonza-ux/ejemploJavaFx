package com.gestionusuarios.registro.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

import java.io.IOException;

public class MenuController {

    @FXML
    private void onRegistrarUsuario(ActionEvent event) {
        try {
            System.out.println("Intentando abrir vista de registro de usuario...");
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gestionusuarios/registro/registro-usuario.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1280, 720));
            stage.setTitle("Registrar Nuevo Usuario");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de Navegación");
            alert.setHeaderText("No se pudo cargar la vista de registro");
            alert.setContentText("Detalles del error: " + e.getMessage());
            alert.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Inesperado");
            alert.setHeaderText("Ocurrió un error al intentar abrir la vista");
            alert.setContentText("Detalles: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void onVerUsuarios(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gestionusuarios/registro/listar-usuario.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1280, 720));
            stage.setTitle("Lista de Usuarios");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de Navegación");
            alert.setHeaderText("No se pudo cargar la vista de lista de usuarios");
            alert.setContentText("Detalles del error: " + e.getMessage());
            alert.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Inesperado");
            alert.setHeaderText("Ocurrió un error al intentar abrir la vista");
            alert.setContentText("Detalles: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void onCerrarApp() {
        Platform.exit();
    }
}
