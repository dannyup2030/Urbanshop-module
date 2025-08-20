<%-- 
    Document   : index
    Created on : 8/08/2025, 8:05:32 p. m.
    Author     : danny
--%>
<!--resultado.jsp-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
  <body>
    <h1>Resultado del Registro</h1>
    <p><strong>${msg}</strong></p>
    <ul>
        <li>Nombre: ${nombre}</li>
        <li>Precio: ${precio}</li>
        <li>Descripción: ${descripcion}</li>
    </ul>
    <a href="agregarProducto.html">Agregar otro</a>
</body>
</html>
