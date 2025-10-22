package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class MyServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get ServletConfig parameter
        ServletConfig config = getServletConfig();
        String developer = config.getInitParameter("developer");

        // Get ServletContext parameter
        ServletContext context = getServletContext();
        String appName = context.getInitParameter("appName");

        // Display output
        out.println("<h3>ServletConfig & ServletContext Example</h3>");
        out.println("Developer Name: " + developer + "<br>");
        out.println("Application Name: " + appName);
    }
}
