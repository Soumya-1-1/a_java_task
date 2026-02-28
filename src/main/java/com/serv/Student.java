package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/Student")
public class Student extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name   = request.getParameter("name");
        String rollno = request.getParameter("rollno");
        String course = request.getParameter("course");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<style>table{border-collapse:collapse;} td,th{border:1px solid #333; padding:8px 16px;} th{background:#4CAF50;color:white;}</style>");
        out.println("</head><body>");
        out.println("<h2>Student Details</h2>");
        out.println("<table>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");
        out.println("<tr><td>Name</td><td>"    + name   + "</td></tr>");
        out.println("<tr><td>Roll No</td><td>" + rollno + "</td></tr>");
        out.println("<tr><td>Course</td><td>"  + course + "</td></tr>");
        out.println("</table><br/>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}