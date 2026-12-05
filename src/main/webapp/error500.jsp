<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error 500</title>
</head>
<body>

    <h1>Error 500</h1>

    <p>Ocurrió un error interno en el sistema.</p>

    <p>Por favor, intenta nuevamente.</p>

    <a href="<%= request.getContextPath() %>/index.jsp">
        Volver al inicio
    </a>

</body>
</html>
