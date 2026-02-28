package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name       = request.getParameter("name");
        String salary     = request.getParameter("salary");
        String department = request.getParameter("department");

        out.println("<html><body>");
        out.println("<h2>Employee Details</h2>");
        out.println("<table border='1' cellpadding='8' cellspacing='0'>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");
        out.println("<tr><td>Name</td><td>"       + name       + "</td></tr>");
        out.println("<tr><td>Salary</td><td>Rs. " + salary     + "</td></tr>");
        out.println("<tr><td>Department</td><td>" + department + "</td></tr>");
        out.println("</table>");
        out.println("<br/><a href='emp.html'>Go Back</a>");
        out.println("</body></html>");
    }
}