<%@page import="java.util.List"%>
<%@page import="com.modelo.Cita"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Cita> citas =
        (List<Cita>) request.getAttribute("citas");
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>Citas Médicas</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-4">

    <div class="d-flex justify-content-between align-items-center mb-4">

        <h2>Citas Médicas</h2>

        <a class="btn btn-primary"
           href="<%= request.getContextPath() %>/CitaServlet?accion=nuevo">

            Nueva cita

        </a>

    </div>

    <div class="table-responsive">

        <table class="table table-bordered table-striped align-middle">

            <thead class="table-dark">

                <tr>

                    <th>ID</th>
                    <th>Paciente</th>
                    <th>Médico</th>
                    <th>Fecha</th>
                    <th>Hora</th>
                    <th>Motivo</th>
                    <th>Estado</th>
                    <th>Acciones</th>

                </tr>

            </thead>

            <tbody>

            <% if (citas != null) {

                for (Cita c : citas) {
            %>

                <tr>

                    <td>
                        <%= c.getIdCita() %>
                    </td>

                    <td>
                        <%= c.getNombrePaciente() %>
                    </td>

                    <td>
                        <%= c.getNombreMedico() %>
                    </td>

                    <td>
                        <%= c.getFecha() %>
                    </td>

                    <td>
                        <%= c.getHora() %>
                    </td>

                    <td>
                        <%= c.getMotivo() %>
                    </td>

                    <td>

                        <span class="badge bg-secondary">

                            <%= c.getEstado() %>

                        </span>

                    </td>

                    <td>

                        <a class="btn btn-warning btn-sm"
                           href="<%= request.getContextPath() %>/CitaServlet?accion=editar&id=<%= c.getIdCita() %>">

                            Editar

                        </a>

                        <% if (!"CANCELADA".equals(c.getEstado())) { %>

                        <a class="btn btn-danger btn-sm"
                           href="<%= request.getContextPath() %>/CitaServlet?accion=cancelar&id=<%= c.getIdCita() %>"
                           onclick="return confirm('¿Deseas cancelar esta cita?');">

                            Cancelar

                        </a>

                        <% } %>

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