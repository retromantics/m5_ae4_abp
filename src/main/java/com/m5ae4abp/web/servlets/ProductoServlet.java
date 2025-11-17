package com.m5ae4abp.web.servlets;

import com.m5ae4abp.web.DAO.ProductoDaoImpl;
import com.m5ae4abp.web.models.Producto;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        String descripcion = request.getParameter("descripcion");

        Producto p = new Producto(nombre, precio, descripcion);

        new ProductoDaoImpl().crear(p);

        response.sendRedirect("ListaProductosServlet");
    }
}
