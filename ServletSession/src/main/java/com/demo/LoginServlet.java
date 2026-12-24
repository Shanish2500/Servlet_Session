package com.demo;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");
        String course = request.getParameter("course");

        HttpSession session = request.getSession();

        session.setAttribute("id", id);
        session.setAttribute("name", name);
        session.setAttribute("course", course);

        response.sendRedirect("profile");
    }
}