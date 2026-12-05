<%@page import="com.modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario usuario =
        (Usuario) session.getAttribute("usuario");
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>Panel Principal</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<nav class="navbar navbar-dark bg-dark">

    <div class="container">

        <span class="navbar-brand">
            Sistema de Citas Médicas
        </span>

        <a class="btn btn-danger"
           href="<%= request.getContextPath() %>/LogoutServlet">

            Cerrar sesión

        </a>

    </div>

</nav>


<div class="container mt-5">

    <div class="card shadow mb-4">

        <div class="card-body">

            <h2 class="mb-3">
                Panel Principal
            </h2>

            <% if (usuario != null) { %>

                <p class="fs-5">

                    Bienvenido,
                    <strong>
                        <%= usuario.getNombre() %>
                    </strong>

                </p>

                <p>

                    Rol:

                    <span class="badge bg-primary">

                        <%= usuario.getRol() %>

                    </span>

                </p>

            <% } %>

        </div>

    </div>


    <h4 class="mb-4">
        Opciones del sistema
    </h4>


    <div class="row g-4 mb-5">


        <!-- PACIENTES -->

        <div class="col-md-6 col-lg-4">

            <div class="card h-100 shadow-sm">

                <div class="card-body">

                    <h5 class="card-title">
                        Pacientes
                    </h5>

                    <p class="card-text">

                        Registrar, consultar,
                        editar y dar de baja
                        pacientes.

                    </p>

                    <a class="btn btn-primary"
                       href="<%= request.getContextPath() %>/PacienteServlet?accion=listar">

                        Administrar pacientes

                    </a>

                </div>

            </div>

        </div>


        <!-- CITAS -->

        <div class="col-md-6 col-lg-4">

            <div class="card h-100 shadow-sm">

                <div class="card-body">

                    <h5 class="card-title">
                        Citas
                    </h5>

                    <p class="card-text">

                        Registrar, consultar,
                        editar y cancelar
                        citas médicas.

                    </p>

                    <a class="btn btn-primary"
                       href="<%= request.getContextPath() %>/CitaServlet?accion=listar">

                        Administrar citas

                    </a>

                </div>

            </div>

        </div>


        <!-- API REST -->

        <div class="col-md-6 col-lg-4">

            <div class="card h-100 shadow-sm">

                <div class="card-body">

                    <h5 class="card-title">
                        API REST
                    </h5>

                    <p class="card-text">

                        Información obtenida
                        dinámicamente mediante
                        JSON y fetch().

                    </p>

                    <button class="btn btn-success"
                            type="button"
                            onclick="cargarCitas()">

                        Actualizar citas

                    </button>

                </div>

            </div>

        </div>


    </div>


    <!-- TABLA DINÁMICA FETCH -->

    <div class="card shadow mb-5">

        <div class="card-body">

            <div class="d-flex justify-content-between
                        align-items-center mb-3">

                <h4>
                    Citas obtenidas desde API REST
                </h4>

                <span class="badge bg-success">
                    JSON + fetch()
                </span>

            </div>


            <div id="mensajeApi"
                 class="alert alert-info">

                Cargando información...

            </div>


            <div class="table-responsive">

                <table class="table table-striped table-bordered">

                    <thead class="table-dark">

                        <tr>

                            <th>ID</th>
                            <th>Paciente</th>
                            <th>Médico</th>
                            <th>Fecha</th>
                            <th>Hora</th>
                            <th>Motivo</th>
                            <th>Estado</th>

                        </tr>

                    </thead>


                    <tbody id="tablaCitas">

                    </tbody>

                </table>

            </div>

        </div>

    </div>

</div>


<script>

async function cargarCitas() {

    const tabla =
        document.getElementById("tablaCitas");

    const mensaje =
        document.getElementById("mensajeApi");

    tabla.innerHTML = "";

    mensaje.className =
        "alert alert-info";

    mensaje.textContent =
        "Cargando citas desde la API...";


    try {

        const respuesta =
            await fetch(
                "<%= request.getContextPath() %>/api/citas"
            );


        if (!respuesta.ok) {

            throw new Error(
                "Error HTTP: "
                + respuesta.status
            );
        }


        const citas =
            await respuesta.json();


        if (citas.length === 0) {

            mensaje.className =
                "alert alert-warning";

            mensaje.textContent =
                "No existen citas registradas.";

            return;
        }


        citas.forEach(cita => {

            const fila =
                document.createElement("tr");


            fila.innerHTML = `

                <td>${cita.idCita}</td>

                <td>
                    ${cita.nombrePaciente}
                </td>

                <td>
                    ${cita.nombreMedico}
                </td>

                <td>
                    ${cita.fecha}
                </td>

                <td>
                    ${cita.hora}
                </td>

                <td>
                    ${cita.motivo}
                </td>

                <td>

                    <span class="badge bg-secondary">

                        ${cita.estado}

                    </span>

                </td>

            `;


            tabla.appendChild(fila);

        });


        mensaje.className =
            "alert alert-success";

        mensaje.textContent =
            "Citas cargadas correctamente desde la API REST.";


    } catch (error) {

        mensaje.className =
            "alert alert-danger";

        mensaje.textContent =
            "No fue posible consultar la API.";

        console.error(error);
    }

}


/*
    Ejecutamos fetch automáticamente
    al abrir el panel.
*/

document.addEventListener(
    "DOMContentLoaded",
    cargarCitas
);

</script>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>


</body>

</html>