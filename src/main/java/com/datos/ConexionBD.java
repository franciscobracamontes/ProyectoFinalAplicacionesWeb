package com.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=ProyectoFinalCitas;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USUARIO = "proyecto_app";
    private static final String PASSWORD = "ProyectoApp123!";

    private static final ConexionBD instancia = new ConexionBD();

    private ConexionBD() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                    "No se encontró el driver de SQL Server", e
            );
        }
    }

    public static ConexionBD getInstancia() {
        return instancia;
    }

    public Connection getConexion() throws SQLException {
        return DriverManager.getConnection(
                URL,
                USUARIO,
                PASSWORD
        );
    }
}