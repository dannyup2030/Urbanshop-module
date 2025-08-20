package com.urbanshop;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "controllers", urlPatterns = {"/controllers"})
public class controllers extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recibir los datos del formulario HTML
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String precio = request.getParameter("precio");
        String cantidad = request.getParameter("cantidad");

        // Configurar tipo de respuesta
        response.setContentType("text/html;charset=UTF-8");

        // Mostrar resultado en el navegador
        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html><head><title>Producto Agregado</title></head><body>");
        response.getWriter().println("<h2>Producto agregado correctamente</h2>");
        response.getWriter().println("<p>Código: " + codigo + "</p>");
        response.getWriter().println("<p>Nombre: " + nombre + "</p>");
        response.getWriter().println("<p>Precio: $" + precio + "</p>");
        response.getWriter().println("<p>Cantidad: " + cantidad + "</p>");
        response.getWriter().println("<a href='agregarProducto.html'>Volver</a>");
        response.getWriter().println("</body></html>");
    }
}
