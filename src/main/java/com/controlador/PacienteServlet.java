package com.controlador;

import com.dao.PacienteDAO;
import com.modelo.Paciente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "PacienteServlet", urlPatterns = {"/PacienteServlet"})
public class PacienteServlet extends HttpServlet {

    private final PacienteDAO pacienteDAO = new PacienteDAO();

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
                    request.getRequestDispatcher("/pacientes/formulario.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(
                            request.getParameter("id")
                    );

                    Paciente paciente =
                            pacienteDAO.obtenerPorId(idEditar);

                    if (paciente == null) {
                        response.sendError(
                                HttpServletResponse.SC_NOT_FOUND
                        );
                        return;
                    }

                    request.setAttribute("paciente", paciente);

                    request.getRequestDispatcher("/pacientes/formulario.jsp")
                            .forward(request, response);
                    break;

                case "eliminar":
                    int idEliminar = Integer.parseInt(
                            request.getParameter("id")
                    );

                    pacienteDAO.eliminarLogicamente(idEliminar);

                    response.sendRedirect(
                            request.getContextPath()
                            + "/PacienteServlet?accion=listar"
                    );
                    break;

                case "listar":
                default:

                    List<Paciente> pacientes =
                            pacienteDAO.listar();

                    request.setAttribute(
                            "pacientes",
                            pacientes
                    );

                    request.getRequestDispatcher("/pacientes/lista.jsp")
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

        String accion = request.getParameter("accion");

        try {

            String nombre =
                    request.getParameter("nombre");

            String apellido =
                    request.getParameter("apellido");

            String telefono =
                    request.getParameter("telefono");

            String correo =
                    request.getParameter("correo");

            String fechaTexto =
                    request.getParameter("fechaNacimiento");

            // Validación del lado servidor
            if (nombre == null || nombre.trim().isEmpty()
                    || apellido == null || apellido.trim().isEmpty()) {

                request.setAttribute(
                        "error",
                        "El nombre y el apellido son obligatorios."
                );

                request.getRequestDispatcher("/pacientes/formulario.jsp")
                        .forward(request, response);

                return;
            }

            Paciente paciente = new Paciente();

            paciente.setNombre(nombre.trim());
            paciente.setApellido(apellido.trim());
            paciente.setTelefono(telefono);
            paciente.setCorreo(correo);

            if (fechaTexto != null
                    && !fechaTexto.trim().isEmpty()) {

                paciente.setFechaNacimiento(
                        Date.valueOf(fechaTexto)
                );
            }

            boolean resultado;

            if ("actualizar".equals(accion)) {

                int id = Integer.parseInt(
                        request.getParameter("idPaciente")
                );

                paciente.setIdPaciente(id);

                resultado =
                        pacienteDAO.actualizar(paciente);

            } else {

                resultado =
                        pacienteDAO.insertar(paciente);
            }

            if (!resultado) {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );

                return;
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/PacienteServlet?accion=listar"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }
}
