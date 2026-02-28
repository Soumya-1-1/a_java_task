package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/NameEmailServlet")
public class NameEmailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name  = request.getParameter("name");
        String email = request.getParameter("email");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Submitted Details</h2>");
        out.println("<p><b>Name:</b> "  + name  + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}