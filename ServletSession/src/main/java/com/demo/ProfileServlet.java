package com.demo;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if (session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        out.println("<h2>Student Profile</h2>");

        out.println("ID: " + session.getAttribute("id") + "<br>");

        out.println("Name: " + session.getAttribute("name"));

        out.println("<br><br>");

        out.println("<a href='course'>View Course</a>");

        out.println("<br><br>");

        out.println("<a href='logout'>Logout</a>");
    }
}