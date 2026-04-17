package com.gestionusuarios.registro.service;

import com.gestionusuarios.registro.model.Usuario;
import com.gestionusuarios.registro.repository.UsuarioRepository;
import com.gestionusuarios.registro.repository.UsuarioRepositoryImpl;

import java.util.List;

public class UsuarioService {
    private UsuarioRepository usuarioRepository;
    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepositoryImpl();
    }

    public String registrarNuevoUsuario(Usuario usuario){

        if(usuario == null){
            return "no puede ser nulo";
        }

        if(usuario.getRut().isEmpty() || usuario.getRut().trim().length()< 8){
            return "Rut no puede estar vacio y debe tener al menos 8 caracteres";
        }

        Usuario usuarioExistente = usuarioRepository.obtenerUsuarioPorRut(usuario.getRut());

        if(usuarioExistente != null){
            return "El usuario con el RUT " + usuario.getRut() + " ya existe.";
        }

        if(usuario.getEdad()< 18){
            return "Debes tener minimo 18 años";
        }


        boolean exito = usuarioRepository.registrarUsuario(usuario);
        if(exito){
            return "Usuario registrado exitosamente";
        }else {
            return "Error al registrar el usuario";
        }
    }


    public List<Usuario> buscarUsuarioPorPlan(String plan){
        return usuarioRepository.obtenerUsuarioPorPlan(plan);
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarioRepository.obtenerTodos();
    }

    public Usuario iniciarSesion(String rut, String contrasena){
        if(rut == null || rut.trim().isEmpty()){
            return null;
        }
        if(contrasena == null || contrasena.trim().isEmpty()){
            return null;
        }

        return usuarioRepository.iniciarSesion(rut, contrasena);
    }

}
