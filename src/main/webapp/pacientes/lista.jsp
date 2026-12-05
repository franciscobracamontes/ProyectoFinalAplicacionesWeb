<%@page import="java.util.List"%>
<%@page import="com.modelo.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Paciente> pacientes =
        (List<Paciente>) request.getAttribute("pacientes");
%>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>Pacientes</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body>

<div class="container mt-4">

    <div class="d-flex justify-content-between align-items-center mb-4">

        <h2>Pacientes</h2>

        <a class="btn btn-primary"
           href="<%= request.getContextPath() %>/PacienteServlet?accion=nuevo">

            Nuevo paciente

        </a>

    </div>

    <div class="table-responsive">

        <table class="table table-striped table-bordered">

            <thead class="table-dark">

                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Teléfono</th>
                    <th>Correo</th>
                    <th>Fecha de nacimiento</th>
                    <th>Acciones</th>
                </tr>

            </thead>

            <tbody>

            <% if (pacientes != null) {

                for (Paciente p : pacientes) {
            %>

                <tr>

                    <td><%= p.getIdPaciente() %></td>

                    <td>
                        <%= p.getNombre() %>
                        <%= p.getApellido() %>
                    </td>

                    <td><%= p.getTelefono() == null ? "" : p.getTelefono() %></td>

                    <td><%= p.getCorreo() == null ? "" : p.getCorreo() %></td>

                    <td>
                        <%= p.getFechaNacimiento() == null
                                ? ""
                                : p.getFechaNacimiento() %>
                    </td>

                    <td>

                        <a class="btn btn-warning btn-sm"
                           href="<%= request.getContextPath() %>/PacienteServlet?accion=editar&id=<%= p.getIdPaciente() %>">

                            Editar

                        </a>

                        <a class="btn btn-danger btn-sm"
                           href="<%= request.getContextPath() %>/PacienteServlet?accion=eliminar&id=<%= p.getIdPaciente() %>"
                           onclick="return confirm('¿Deseas dar de baja a este paciente?');">

                            Baja

                        </a>

                    </td>

                </tr>

            <%
                }
            }
            %>

            </tbody>

        </table>

    </div>

    <a class="btn btn-secondary"
       href="<%= request.getContextPath() %>/principal.jsp">

        Volver al panel

    </a>

</div>

</body>
</html>