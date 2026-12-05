<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <title>Sistema de Citas Médicas</title>
</head>

<body>

    <h1>Sistema de Citas Médicas</h1>

    <h2>Iniciar sesión</h2>

    <% if (request.getAttribute("error") != null) { %>

        <p style="color:red;">
            <%= request.getAttribute("error") %>
        </p>

    <% } %>

    <form action="LoginServlet" method="POST">

        <label>Usuario:</label>
        <input
            type="text"
            name="usuario"
            required>

        <br><br>

        <label>Contraseña:</label>
        <input
            type="password"
            name="password"
            required>

        <br><br>

        <button type="submit">
            Ingresar
        </button>

    </form>

</body>

</html>