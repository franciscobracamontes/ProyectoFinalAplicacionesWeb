package com.datos;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion =
                ConexionBD.getInstancia().getConexion()) {

            if (conexion != null) {
                System.out.println(
                        "CONEXION EXITOSA A ProyectoFinalCitas"
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "ERROR DE CONEXION: " + e.getMessage()
            );
        }
    }
}