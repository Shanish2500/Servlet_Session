package com.demo;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/timeout-login")
public class TimeoutLoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if ("true".equals(request.getParameter("expired"))) {
            out.println("<h3>Session Expired! Please Login Again.</h3>");
        }

        out.println("<a href='timeout-login.jsp'>Go to Login</a>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        String password = request.getParameter("password");

        if (username.equals("admin") &&
            password.equals("1234")) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            session.setMaxInactiveInterval(120);

            response.sendRedirect("dashboard");

        } else {

            response.getWriter().println("Invalid Login!");
        }
    }
}