<%@page import="com.modelo.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Paciente paciente =
        (Paciente) request.getAttribute("paciente");

    boolean editando = paciente != null;
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>
        <%= editando ? "Editar Paciente" : "Nuevo Paciente" %>
    </title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-4">

    <div class="row justify-content-center">

        <div class="col-md-8 col-lg-6">

            <div class="card shadow">

                <div class="card-body">

                    <h2 class="mb-4">

                        <%= editando
                                ? "Editar Paciente"
                                : "Nuevo Paciente" %>

                    </h2>

                    <% if (request.getAttribute("error") != null) { %>

                        <div class="alert alert-danger">

                            <%= request.getAttribute("error") %>

                        </div>

                    <% } %>

                    <form
                        action="<%= request.getContextPath() %>/PacienteServlet"
                        method="POST"
                        class="needs-validation"
                        novalidate>

                        <input type="hidden"
                               name="accion"
                               value="<%= editando
                                       ? "actualizar"
                                       : "insertar" %>">

                        <% if (editando) { %>

                            <input type="hidden"
                                   name="idPaciente"
                                   value="<%= paciente.getIdPaciente() %>">

                        <% } %>

                        <div class="mb-3">

                            <label class="form-label">
                                Nombre
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="nombre"
                                   required
                                   value="<%= editando
                                           ? paciente.getNombre()
                                           : "" %>">

                            <div class="invalid-feedback">
                                Escribe el nombre.
                            </div>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Apellido
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="apellido"
                                   required
                                   value="<%= editando
                                           ? paciente.getApellido()
                                           : "" %>">

                            <div class="invalid-feedback">
                                Escribe el apellido.
                            </div>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Teléfono
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="telefono"
                                   value="<%= editando
                                           && paciente.getTelefono() != null
                                           ? paciente.getTelefono()
                                           : "" %>">

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Correo
                            </label>

                            <input type="email"
                                   class="form-control"
                                   name="correo"
                                   value="<%= editando
                                           && paciente.getCorreo() != null
                                           ? paciente.getCorreo()
                                           : "" %>">

                            <div class="invalid-feedback">
                                Escribe un correo válido.
                            </div>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Fecha de nacimiento
                            </label>

                            <input type="date"
                                   class="form-control"
                                   name="fechaNacimiento"
                                   value="<%= editando
                                           && paciente.getFechaNacimiento() != null
                                           ? paciente.getFechaNacimiento()
                                           : "" %>">

                        </div>

                        <button type="submit"
                                class="btn btn-primary">

                            Guardar

                        </button>

                        <a class="btn btn-secondary"
                           href="<%= request.getContextPath() %>/PacienteServlet?accion=listar">

                            Cancelar

                        </a>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>


<script>

(() => {

    'use strict';

    const forms =
        document.querySelectorAll('.needs-validation');

    Array.from(forms).forEach(form => {

        form.addEventListener(
            'submit',
            event => {

                if (!form.checkValidity()) {

                    event.preventDefault();
                    event.stopPropagation();
                }

                form.classList.add(
                    'was-validated'
                );
            },
            false
        );

    });

})();

</script>

</body>

</html>