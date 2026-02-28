package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/HiddenFieldServlet")
public class Hidden extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId   = request.getParameter("userId");   // hidden field
        String username = request.getParameter("username");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Retrieved Form Data</h2>");
        out.println("<p><b>Username (visible):</b> " + username + "</p>");
        out.println("<p><b>User ID (hidden field):</b> " + userId + "</p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}