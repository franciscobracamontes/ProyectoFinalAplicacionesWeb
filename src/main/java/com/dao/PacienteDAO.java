package com.dao;

import com.datos.ConexionBD;
import com.modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public List<Paciente> listar() {

        List<Paciente> lista = new ArrayList<>();

        String sql =
                "SELECT id_paciente, nombre, apellido, telefono, correo, "
                + "fecha_nacimiento, activo "
                + "FROM pacientes "
                + "WHERE activo = 1 "
                + "ORDER BY id_paciente DESC";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql);

             ResultSet rs =
                     ps.executeQuery()) {

            while (rs.next()) {

                Paciente p = new Paciente();

                p.setIdPaciente(
                        rs.getInt("id_paciente")
                );

                p.setNombre(
                        rs.getString("nombre")
                );

                p.setApellido(
                        rs.getString("apellido")
                );

                p.setTelefono(
                        rs.getString("telefono")
                );

                p.setCorreo(
                        rs.getString("correo")
                );

                p.setFechaNacimiento(
                        rs.getDate("fecha_nacimiento")
                );

                p.setActivo(
                        rs.getBoolean("activo")
                );

                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }


    public boolean insertar(Paciente p) {

        String sql =
                "INSERT INTO pacientes "
                + "(nombre, apellido, telefono, correo, fecha_nacimiento, activo) "
                + "VALUES (?, ?, ?, ?, ?, 1)";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());
            ps.setDate(5, p.getFechaNacimiento());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    public Paciente obtenerPorId(int id) {

        String sql =
                "SELECT id_paciente, nombre, apellido, telefono, correo, "
                + "fecha_nacimiento, activo "
                + "FROM pacientes "
                + "WHERE id_paciente = ?";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Paciente p = new Paciente();

                    p.setIdPaciente(
                            rs.getInt("id_paciente")
                    );

                    p.setNombre(
                            rs.getString("nombre")
                    );

                    p.setApellido(
                            rs.getString("apellido")
                    );

                    p.setTelefono(
                            rs.getString("telefono")
                    );

                    p.setCorreo(
                            rs.getString("correo")
                    );

                    p.setFechaNacimiento(
                            rs.getDate("fecha_nacimiento")
                    );

                    p.setActivo(
                            rs.getBoolean("activo")
                    );

                    return p;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    public boolean actualizar(Paciente p) {

        String sql =
                "UPDATE pacientes "
                + "SET nombre = ?, apellido = ?, telefono = ?, "
                + "correo = ?, fecha_nacimiento = ? "
                + "WHERE id_paciente = ?";

        try (Connection con =
                     ConexionBD.getInstancia().getConexion();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());
            ps.setDate(5, p.getFechaNacimiento());
            ps.setInt(6, p.getIdPaciente());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    public boolean eliminarLogicamente(int id) {

        String sql =
                "UPDATE pacientes "
                + "SET activo = 0 "
                + "WHERE id_paciente = ?";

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