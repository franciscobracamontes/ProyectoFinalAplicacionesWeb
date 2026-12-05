<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error 404</title>
</head>
<body>

    <h1>Error 404</h1>

    <p>La página que intentas consultar no existe.</p>

    <a href="<%= request.getContextPath() %>/index.jsp">
        Volver al inicio
    </a>

</body>
</html>