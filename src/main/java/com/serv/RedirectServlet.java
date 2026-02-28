package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RedirectServlet")
public class RedirectServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name    = request.getParameter("name");
        String message = request.getParameter("message");

        // Validate: if fields are filled, redirect to success.html
        if (name != null && !name.trim().isEmpty() &&
                message != null && !message.trim().isEmpty()) {

            // sendRedirect() — do NOT write any output before this line
            response.sendRedirect("success.html");

        } else {
            // Show error if fields are empty
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<html><body>");
            out.println("<p style='color:red;'>All fields are required!</p>");
            out.println("<a href='redirect.html'>Go Back</a>");
            out.println("</body></html>");
        }
    }
}