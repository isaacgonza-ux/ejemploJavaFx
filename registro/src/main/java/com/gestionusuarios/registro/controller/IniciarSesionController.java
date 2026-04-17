package com.gestionusuarios.registro.controller;

import com.gestionusuarios.registro.model.Usuario;
import com.gestionusuarios.registro.service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class IniciarSesionController {

    @FXML
    private TextField txtRut;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private Button btnIngresar;

    private UsuarioService usuarioService;

    public IniciarSesionController() {
        this.usuarioService = new UsuarioService();
    }

    @FXML
    protected void onIniciarSesionClick(ActionEvent event) {
        String rut = txtRut.getText();
        String password = txtContrasena.getText();

        if (rut.isEmpty() || password.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos vacíos", "Por favor, ingrese RUT y contraseña.");
            return;
        }

        Usuario usuarioLogueado = usuarioService.iniciarSesion(rut, password);

        if (usuarioLogueado != null) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Bienvenido " + usuarioLogueado.getNombre());
            irAlMenuPrincipal(event);
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de acceso", "RUT o contraseña incorrectos.");
        }
    }

    private void irAlMenuPrincipal(ActionEvent event) {
        try {
            // Cargar la vista del menú principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gestionusuarios/registro/menu-view.fxml"));
            Parent root = loader.load();

            // Obtener el Stage (ventana) actual y cambiar la escena
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 1280, 720);
            stage.setTitle("Menú Principal - Gimnasio El Fuertote");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error Fatal", "No se pudo cargar el menú principal: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
