package com.dao;

import com.datos.ConexionBD;
import com.modelo.Medico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public List<Medico> listar() {

        List<Medico> lista = new ArrayList<>();

        String sql =
                "SELECT id_medico, nombre, apellido "
                + "FROM medicos "
                + "WHERE activo = 1 "
                + "ORDER BY nombre";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql);

             ResultSet rs =
                     ps.executeQuery()) {

            while (rs.next()) {

                Medico medico = new Medico();

                medico.setIdMedico(
                        rs.getInt("id_medico")
                );

                medico.setNombre(
                        rs.getString("nombre")
                );

                medico.setApellido(
                        rs.getString("apellido")
                );

                lista.add(medico);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}