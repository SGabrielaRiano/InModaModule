/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.inmoda.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Recibir datos del formulario
        String name = request.getParameter("name");
        String category = request.getParameter("category");
        String price = request.getParameter("price");
        
        // Pasar los datos al JSP
        request.setAttribute("name", name);
        request.setAttribute("category", category);
        request.setAttribute("price", price);
        
        // Redirigir al JSP de éxito
        request.getRequestDispatcher("success.jsp").forward(request, response);
    }
}
