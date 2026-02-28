package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name   = request.getParameter("name");
        String age    = request.getParameter("age");
        String course = request.getParameter("course");
        String gender = request.getParameter("gender");

        out.println("<html><body>");
        out.println("<h2>Student Registration Details</h2>");
        out.println("<hr/>");
        out.println("<p><b>Name   :</b> " + name   + "</p>");
        out.println("<p><b>Age    :</b> " + age    + "</p>");
        out.println("<p><b>Course :</b> " + course + "</p>");
        out.println("<p><b>Gender :</b> " + gender + "</p>");
        out.println("<hr/>");
        out.println("<a href='student.html'>Go Back</a>");
        out.println("</body></html>");
    }
}