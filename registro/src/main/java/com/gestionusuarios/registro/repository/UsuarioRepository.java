package com.gestionusuarios.registro.repository;

import com.gestionusuarios.registro.model.Usuario;

import java.util.List;

public interface UsuarioRepository {
    boolean registrarUsuario(Usuario usuario);

    Usuario obtenerUsuarioPorRut(String rut);
    List<Usuario> obtenerUsuarioPorPlan(String plan);
    List<Usuario> obtenerTodos();

    Usuario iniciarSesion(String rut, String contrasena);
    Usuario eliminarUsuario(String rut);
}
