package com.gestionusuarios.registro.controller;

import com.gestionusuarios.registro.model.Plan;
import com.gestionusuarios.registro.model.Usuario;
import com.gestionusuarios.registro.service.UsuarioService;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class RegistroUsuarioController implements Initializable {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtEdad;
    @FXML private PasswordField txtContrasena;
    @FXML private ComboBox<Plan> cbPlan;
    @FXML private TextArea txtDescripcion;

    private final UsuarioService usuarioService;

    public RegistroUsuarioController() {
        this.usuarioService = new UsuarioService();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbPlan.setItems(FXCollections.observableArrayList(Plan.values()));
    }

    @FXML
    private void onRegistrarClick(ActionEvent event) {
        Usuario usuario = new Usuario();
        try {
            // Validacion básica de campos obligatorios
            if (txtRut.getText().isEmpty() || txtNombre.getText().isEmpty() || 
                txtContrasena.getText().isEmpty() || txtEdad.getText().isEmpty() || cbPlan.getValue() == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Campos Incompletos", "Por favor llene todos los campos obligatorios (*).");
                return;
            }

            usuario.setRut(txtRut.getText());
            usuario.setNombre(txtNombre.getText());
            usuario.setApellido(txtApellido.getText());
            usuario.setTelefono(txtTelefono.getText());
            usuario.setContrasena(txtContrasena.getText());
            usuario.setPlan(cbPlan.getValue());
            usuario.setDescrip(txtDescripcion.getText());
            
            // Validar edad númerica
            int edad = Integer.parseInt(txtEdad.getText());
            usuario.setEdad(edad);

            // Llamar al servicio
            String respuesta = usuarioService.registrarNuevoUsuario(usuario);
            
            // Evaluar respuesta (basado en el String de retorno del servicio)
            if (respuesta.toLowerCase().contains("exitosamente")) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Registro Exitoso", respuesta);
                limpiarCampos();
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al Registrar", respuesta);
            }

        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Formato", "La edad debe ser un número válido.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "Ocurrió un error inesperado: " + e.getMessage());
        }
    }

    @FXML
    private void onVolverClick(ActionEvent event) {
        try {
            // Volver al menú principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gestionusuarios/registro/menu-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1280, 720));
            stage.setTitle("Menú Principal");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Navegación", "No se pudo volver al menú principal.");
        }
    }

    private void limpiarCampos() {
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtEdad.clear();
        txtContrasena.clear();
        txtDescripcion.clear();
        cbPlan.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

