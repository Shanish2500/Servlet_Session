package com.demo;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("timeout-login?expired=true");

            return;
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h2>Welcome to Dashboard</h2>");

        out.println("Username: " +
                session.getAttribute("username"));

        out.println("<br><br>");

        out.println("<a href='timeout-logout'>Logout</a>");
    }
}