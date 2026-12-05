package com.dao;

import com.datos.ConexionBD;
import com.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario validarLogin(String usuario, String passwordHash) {

        String sql =
                "SELECT id_usuario, usuario, password_hash, nombre, rol, activo "
                + "FROM usuarios "
                + "WHERE usuario = ? "
                + "AND password_hash = ? "
                + "AND activo = 1";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario u = new Usuario();

                    u.setIdUsuario(rs.getInt("id_usuario"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    u.setNombre(rs.getString("nombre"));
                    u.setRol(rs.getString("rol"));
                    u.setActivo(rs.getBoolean("activo"));

                    return u;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
