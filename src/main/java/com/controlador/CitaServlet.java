package com.controlador;

import com.dao.CitaDAO;
import com.dao.MedicoDAO;
import com.dao.PacienteDAO;

import com.modelo.Cita;
import com.modelo.Medico;
import com.modelo.Paciente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import java.sql.Date;
import java.sql.Time;

import java.util.List;

@WebServlet(name = "CitaServlet", urlPatterns = {"/CitaServlet"})
public class CitaServlet extends HttpServlet {

    private final CitaDAO citaDAO = new CitaDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final MedicoDAO medicoDAO = new MedicoDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        try {

            switch (accion) {

                case "nuevo":

                    cargarCatalogos(request);

                    request.getRequestDispatcher("/citas/formulario.jsp")
                            .forward(request, response);

                    break;

                case "editar":

                    int idEditar =
                            Integer.parseInt(
                                    request.getParameter("id")
                            );

                    Cita cita =
                            citaDAO.obtenerPorId(idEditar);

                    if (cita == null) {

                        response.sendError(
                                HttpServletResponse.SC_NOT_FOUND
                        );

                        return;
                    }

                    request.setAttribute(
                            "cita",
                            cita
                    );

                    cargarCatalogos(request);

                    request.getRequestDispatcher("/citas/formulario.jsp")
                            .forward(request, response);

                    break;

                case "cancelar":

                    int idCancelar =
                            Integer.parseInt(
                                    request.getParameter("id")
                            );

                    citaDAO.cancelar(idCancelar);

                    response.sendRedirect(
                            request.getContextPath()
                            + "/CitaServlet?accion=listar"
                    );

                    break;

                case "listar":
                default:

                    List<Cita> citas =
                            citaDAO.listar();

                    request.setAttribute(
                            "citas",
                            citas
                    );

                    request.getRequestDispatcher("/citas/lista.jsp")
                            .forward(request, response);

                    break;
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion =
                request.getParameter("accion");

        try {

            String idPacienteTexto =
                    request.getParameter("idPaciente");

            String idMedicoTexto =
                    request.getParameter("idMedico");

            String fechaTexto =
                    request.getParameter("fecha");

            String horaTexto =
                    request.getParameter("hora");

            String motivo =
                    request.getParameter("motivo");

            String estado =
                    request.getParameter("estado");

            // VALIDACIÓN DEL SERVIDOR

            if (idPacienteTexto == null
                    || idPacienteTexto.isEmpty()
                    || idMedicoTexto == null
                    || idMedicoTexto.isEmpty()
                    || fechaTexto == null
                    || fechaTexto.isEmpty()
                    || horaTexto == null
                    || horaTexto.isEmpty()
                    || motivo == null
                    || motivo.trim().isEmpty()) {

                request.setAttribute(
                        "error",
                        "Paciente, médico, fecha, hora y motivo son obligatorios."
                );

                cargarCatalogos(request);

                request.getRequestDispatcher("/citas/formulario.jsp")
                        .forward(request, response);

                return;
            }

            Cita cita = new Cita();

            cita.setIdPaciente(
                    Integer.parseInt(idPacienteTexto)
            );

            cita.setIdMedico(
                    Integer.parseInt(idMedicoTexto)
            );

            cita.setFecha(
                    Date.valueOf(fechaTexto)
            );

            /*
             El input type="time" normalmente manda HH:mm.
             Time.valueOf necesita HH:mm:ss.
            */

            if (horaTexto.length() == 5) {
                horaTexto += ":00";
            }

            cita.setHora(
                    Time.valueOf(horaTexto)
            );

            cita.setMotivo(
                    motivo.trim()
            );

            if (estado == null
                    || estado.trim().isEmpty()) {

                estado = "PENDIENTE";
            }

            // Evita estados no permitidos por la BD

            if (!estado.equals("PENDIENTE")
                    && !estado.equals("CONFIRMADA")
                    && !estado.equals("ATENDIDA")
                    && !estado.equals("CANCELADA")) {

                estado = "PENDIENTE";
            }

            cita.setEstado(estado);

            boolean resultado;

            if ("actualizar".equals(accion)) {

                int idCita =
                        Integer.parseInt(
                                request.getParameter("idCita")
                        );

                cita.setIdCita(idCita);

                resultado =
                        citaDAO.actualizar(cita);

            } else {

                resultado =
                        citaDAO.insertar(cita);
            }

            if (!resultado) {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );

                return;
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/CitaServlet?accion=listar"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }

    private void cargarCatalogos(
            HttpServletRequest request) {

        List<Paciente> pacientes =
                pacienteDAO.listar();

        List<Medico> medicos =
                medicoDAO.listar();

        request.setAttribute(
                "pacientes",
                pacientes
        );

        request.setAttribute(
                "medicos",
                medicos
        );
    }
}