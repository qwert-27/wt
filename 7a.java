package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class FormServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Accept parameters from form
        String name = request.getParameter("username");
        String email = request.getParameter("email");

        // Generate response
        out.println("<h2>Form Submitted Successfully!</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Email: " + email + "<br>");
    }
}
