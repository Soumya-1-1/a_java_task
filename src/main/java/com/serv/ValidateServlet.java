package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ValidateServlet")
public class ValidateServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name  = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        out.println("<html><body>");

        // Check if any field is empty or null
        if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                phone == null || phone.trim().isEmpty()) {

            out.println("<p style='color:red; font-size:16px; font-weight:bold;'>"
                    + "Error: All fields are required. Please fill in every field."
                    + "</p>");
            out.println("<a href='validate.html'>Go Back and Fix</a>");

        } else {
            out.println("<p style='color:green; font-size:16px;'>"
                    + "Form submitted successfully!</p>");
            out.println("<p><b>Name:</b>  " + name  + "</p>");
            out.println("<p><b>Email:</b> " + email + "</p>");
            out.println("<p><b>Phone:</b> " + phone + "</p>");
        }

        out.println("</body></html>");
    }
}