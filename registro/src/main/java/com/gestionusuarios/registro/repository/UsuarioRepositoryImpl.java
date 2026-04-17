package com.gestionusuarios.registro.repository;

import com.gestionusuarios.registro.bd.Conexion;
import com.gestionusuarios.registro.model.Plan;
import com.gestionusuarios.registro.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class UsuarioRepositoryImpl implements UsuarioRepository {

    @Override
    public boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, apellido, edad, telefono, contrasena, rut, plan, descrip) VALUES (?,?, ?, ?, ?, ?, ?, ?)";
        try (Connection connect = Conexion.getConnection();
             PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setInt(3, usuario.getEdad());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getContrasena());
            ps.setString(6, usuario.getRut());
            ps.setString(7, usuario.getPlan().name());
            ps.setString(8, usuario.getDescrip());
            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar el usuario: " + e.getMessage());
            return false;
        }

    }

    @Override
    public Usuario obtenerUsuarioPorRut(String rut) {
        String sql = "SELECT * FROM usuarios WHERE rut = ?";
        try (Connection connect = Conexion.getConnection();
             PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setString(1, rut);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setEdad(rs.getInt("edad"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setRut(rs.getString("rut"));
                usuario.setPlan(Plan.valueOf(rs.getString("plan")));
                usuario.setDescrip(rs.getString("descrip"));
                return usuario;
            }
            return null;
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por RUT: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Usuario> obtenerUsuarioPorPlan(String plan) {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuarios WHERE plan = ?";
        try (Connection connect = Conexion.getConnection();

             PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setString(1, plan);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setEdad(rs.getInt("edad"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setRut(rs.getString("rut"));
                usuario.setPlan(Plan.valueOf(rs.getString("plan")));
                usuario.setDescrip(rs.getString("descrip"));
                usuarios.add(usuario);

            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por plan: " + e.getMessage());
            return null;
        }
        return usuarios;
    }

    @Override
    public List<Usuario> obtenerTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection connect = Conexion.getConnection();
             PreparedStatement ps = connect.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setEdad(rs.getInt("edad"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setRut(rs.getString("rut"));
                try {
                    usuario.setPlan(Plan.valueOf(rs.getString("plan")));
                } catch (IllegalArgumentException | NullPointerException e) {
                    // Manejar caso donde el plan no sea válido o sea nulo
                    usuario.setPlan(null);
                }
                usuario.setDescrip(rs.getString("descrip"));
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todos los usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    @Override
    public Usuario iniciarSesion(String rut, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE rut = ? AND contrasena = ?";
        try (Connection connect = Conexion.getConnection();
             PreparedStatement ps = connect.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setEdad(rs.getInt("edad"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setRut(rs.getString("rut"));
                usuario.setContrasena(rs.getString("contrasena"));
                usuario.setPlan(Plan.valueOf(rs.getString("plan")));
                usuario.setDescrip(rs.getString("descrip"));
                return usuario;
            }
            return null;
        } catch (SQLException e) {
            System.err.println("Error al iniciar sesión: " + e.getMessage());


        }
        return null;
    }
}