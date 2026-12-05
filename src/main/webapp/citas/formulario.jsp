<%@page import="java.util.List"%>
<%@page import="com.modelo.Cita"%>
<%@page import="com.modelo.Paciente"%>
<%@page import="com.modelo.Medico"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Cita cita =
        (Cita) request.getAttribute("cita");

    List<Paciente> pacientes =
        (List<Paciente>) request.getAttribute("pacientes");

    List<Medico> medicos =
        (List<Medico>) request.getAttribute("medicos");

    boolean editando =
        cita != null;
%>

<!DOCTYPE html>

<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>
        <%= editando ? "Editar Cita" : "Nueva Cita" %>
    </title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-4">

<div class="row justify-content-center">

<div class="col-md-8">

<div class="card shadow">

<div class="card-body">

<h2 class="mb-4">

    <%= editando
        ? "Editar Cita"
        : "Nueva Cita" %>

</h2>


<% if (request.getAttribute("error") != null) { %>

<div class="alert alert-danger">

    <%= request.getAttribute("error") %>

</div>

<% } %>


<form action="<%= request.getContextPath() %>/CitaServlet"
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
       name="idCita"
       value="<%= cita.getIdCita() %>">

<% } %>


<div class="mb-3">

<label class="form-label">

    Paciente

</label>

<select class="form-select"
        name="idPaciente"
        required>

<option value="">

    Selecciona un paciente

</option>


<%
if (pacientes != null) {

    for (Paciente p : pacientes) {

        boolean seleccionado =
            editando
            && cita.getIdPaciente()
               == p.getIdPaciente();
%>


<option value="<%= p.getIdPaciente() %>"
        <%= seleccionado ? "selected" : "" %>>

    <%= p.getNombre() %>
    <%= p.getApellido() %>

</option>


<%
    }
}
%>

</select>

<div class="invalid-feedback">

    Selecciona un paciente.

</div>

</div>


<div class="mb-3">

<label class="form-label">

    Médico

</label>

<select class="form-select"
        name="idMedico"
        required>

<option value="">

    Selecciona un médico

</option>


<%
if (medicos != null) {

    for (Medico m : medicos) {

        boolean seleccionado =
            editando
            && cita.getIdMedico()
               == m.getIdMedico();
%>


<option value="<%= m.getIdMedico() %>"
        <%= seleccionado ? "selected" : "" %>>

    <%= m.getNombre() %>
    <%= m.getApellido() %>

</option>


<%
    }
}
%>

</select>

<div class="invalid-feedback">

    Selecciona un médico.

</div>

</div>


<div class="row">

<div class="col-md-6 mb-3">

<label class="form-label">

    Fecha

</label>

<input type="date"
       class="form-control"
       name="fecha"
       required
       value="<%= editando
               ? cita.getFecha()
               : "" %>">

<div class="invalid-feedback">

    Selecciona la fecha.

</div>

</div>


<div class="col-md-6 mb-3">

<label class="form-label">

    Hora

</label>

<input type="time"
       class="form-control"
       name="hora"
       required
       value="<%= editando
               ? cita.getHora()
                     .toString()
                     .substring(0,5)
               : "" %>">

<div class="invalid-feedback">

    Selecciona la hora.

</div>

</div>

</div>


<div class="mb-3">

<label class="form-label">

    Motivo

</label>

<textarea class="form-control"
          name="motivo"
          required
          rows="3"><%= editando
                     ? cita.getMotivo()
                     : "" %></textarea>

<div class="invalid-feedback">

    Escribe el motivo de la cita.

</div>

</div>


<div class="mb-3">

<label class="form-label">

    Estado

</label>

<select class="form-select"
        name="estado">

<option value="PENDIENTE"
<%= editando
&& "PENDIENTE".equals(cita.getEstado())
? "selected" : "" %>>

Pendiente

</option>


<option value="CONFIRMADA"
<%= editando
&& "CONFIRMADA".equals(cita.getEstado())
? "selected" : "" %>>

Confirmada

</option>


<option value="ATENDIDA"
<%= editando
&& "ATENDIDA".equals(cita.getEstado())
? "selected" : "" %>>

Atendida

</option>


<option value="CANCELADA"
<%= editando
&& "CANCELADA".equals(cita.getEstado())
? "selected" : "" %>>

Cancelada

</option>

</select>

</div>


<button class="btn btn-primary"
        type="submit">

    Guardar

</button>


<a class="btn btn-secondary"
   href="<%= request.getContextPath() %>/CitaServlet?accion=listar">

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
    document.querySelectorAll(
        '.needs-validation'
    );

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
