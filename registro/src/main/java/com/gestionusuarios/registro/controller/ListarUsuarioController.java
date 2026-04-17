package com.gestionusuarios.registro.controller;

import com.gestionusuarios.registro.model.Usuario;
import com.gestionusuarios.registro.service.UsuarioService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ListarUsuarioController {

    @FXML
    private TableView<Usuario> tablaUsuarios;

    @FXML
    private TableColumn<Usuario, Integer> colId;

    @FXML
    private TableColumn<Usuario, String> colNombre;

    @FXML
    private TableColumn<Usuario, String> colApellido;

    @FXML
    private TableColumn<Usuario, String> colRut;

    @FXML
    private TableColumn<Usuario, Integer> colEdad;

    @FXML
    private TableColumn<Usuario, String> colTelefono;

    @FXML
    private TableColumn<Usuario, String> colContrasena;

    @FXML
    private TableColumn<Usuario, String> colPlan;

    @FXML
    private TableColumn<Usuario, String> colDescrip;

    private UsuarioService usuarioService;

    @FXML
    public void initialize() {
        usuarioService = new UsuarioService();
        configurarColumnas();
        cargarUsuarios();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colContrasena.setCellValueFactory(new PropertyValueFactory<>("contrasena"));
        colPlan.setCellValueFactory(new PropertyValueFactory<>("plan"));
        colDescrip.setCellValueFactory(new PropertyValueFactory<>("descrip"));
    }

    @FXML
    public void listarUsuarios(ActionEvent event) {
        cargarUsuarios();
    }
    
    private void cargarUsuarios(){
        List<Usuario> usuarios = usuarioService.obtenerTodosLosUsuarios();
        ObservableList<Usuario> datosUsuarios = FXCollections.observableArrayList(usuarios);
        tablaUsuarios.setItems(datosUsuarios);
    }
}
