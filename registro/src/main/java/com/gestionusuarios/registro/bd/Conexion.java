package com.gestionusuarios.registro.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {


    private static final String URL = "jdbc:mysql://localhost:3306/gimnasio_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Contrasena123..";

    // Variable estática que guardará nuestra única conexión
    private static Connection connect = null;

    // Constructor privado para evitar que alguien haga "new DatabaseConnection()"
    private Conexion() {
    }

    // Método principal que usarán tus Repositorios
    public static Connection getConnection() {
        try {
            // Si la conexión no existe, o si se cerró por algún motivo, la creamos
            if (connect == null || connect.isClosed()) {
                connect= DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println(" Conexión a la base de datos establecida exitosamente.");
            }
        } catch (SQLException e) {
            System.err.println(" Error al conectar con la base de datos.");
            e.printStackTrace();
        }
        return connect;
    }
}