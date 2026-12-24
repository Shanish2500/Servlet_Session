package com.demo;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/course")
public class CourseServlet extends HttpServlet {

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

        out.println("<h2>Student Course</h2>");

        out.println("Course: " +
                session.getAttribute("course"));

        out.println("<br><br>");

        out.println("<a href='profile'>Back to Profile</a>");

        out.println("<br><br>");

        out.println("<a href='logout'>Logout</a>");
    }
}