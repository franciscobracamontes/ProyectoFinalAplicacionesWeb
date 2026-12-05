package com.dao;

import com.datos.ConexionBD;
import com.modelo.Cita;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public List<Cita> listar() {

        List<Cita> lista = new ArrayList<>();

        String sql =
                "SELECT c.id_cita, c.id_paciente, c.id_medico, "
                + "c.fecha, c.hora, c.motivo, c.estado, "
                + "p.nombre + ' ' + p.apellido AS paciente, "
                + "m.nombre + ' ' + m.apellido AS medico "
                + "FROM citas c "
                + "INNER JOIN pacientes p ON c.id_paciente = p.id_paciente "
                + "INNER JOIN medicos m ON c.id_medico = m.id_medico "
                + "ORDER BY c.fecha DESC, c.hora DESC";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql);

             ResultSet rs =
                     ps.executeQuery()) {

            while (rs.next()) {

                Cita cita = new Cita();

                cita.setIdCita(
                        rs.getInt("id_cita")
                );

                cita.setIdPaciente(
                        rs.getInt("id_paciente")
                );

                cita.setIdMedico(
                        rs.getInt("id_medico")
                );

                cita.setFecha(
                        rs.getDate("fecha")
                );

                cita.setHora(
                        rs.getTime("hora")
                );

                cita.setMotivo(
                        rs.getString("motivo")
                );

                cita.setEstado(
                        rs.getString("estado")
                );

                cita.setNombrePaciente(
                        rs.getString("paciente")
                );

                cita.setNombreMedico(
                        rs.getString("medico")
                );

                lista.add(cita);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }


    public Cita obtenerPorId(int id) {

        String sql =
                "SELECT id_cita, id_paciente, id_medico, "
                + "fecha, hora, motivo, estado "
                + "FROM citas "
                + "WHERE id_cita = ?";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Cita cita = new Cita();

                    cita.setIdCita(
                            rs.getInt("id_cita")
                    );

                    cita.setIdPaciente(
                            rs.getInt("id_paciente")
                    );

                    cita.setIdMedico(
                            rs.getInt("id_medico")
                    );

                    cita.setFecha(
                            rs.getDate("fecha")
                    );

                    cita.setHora(
                            rs.getTime("hora")
                    );

                    cita.setMotivo(
                            rs.getString("motivo")
                    );

                    cita.setEstado(
                            rs.getString("estado")
                    );

                    return cita;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    public boolean insertar(Cita cita) {

        String sql =
                "INSERT INTO citas "
                + "(id_paciente, id_medico, fecha, hora, motivo, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, cita.getIdPaciente());
            ps.setInt(2, cita.getIdMedico());
            ps.setDate(3, cita.getFecha());
            ps.setTime(4, cita.getHora());
            ps.setString(5, cita.getMotivo());
            ps.setString(6, cita.getEstado());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    public boolean actualizar(Cita cita) {

        String sql =
                "UPDATE citas "
                + "SET id_paciente = ?, "
                + "id_medico = ?, "
                + "fecha = ?, "
                + "hora = ?, "
                + "motivo = ?, "
                + "estado = ? "
                + "WHERE id_cita = ?";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, cita.getIdPaciente());
            ps.setInt(2, cita.getIdMedico());
            ps.setDate(3, cita.getFecha());
            ps.setTime(4, cita.getHora());
            ps.setString(5, cita.getMotivo());
            ps.setString(6, cita.getEstado());
            ps.setInt(7, cita.getIdCita());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    public boolean cancelar(int id) {

        String sql =
                "UPDATE citas "
                + "SET estado = 'CANCELADA' "
                + "WHERE id_cita = ?";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}