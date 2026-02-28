package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/Check")
public class Check extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String[] skills = request.getParameterValues("skills");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Selected Skills</h2>");

        if (skills != null && skills.length > 0) {
            out.println("<ul>");
            for (String skill : skills) {
                out.println("<li>" + skill + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<p>No skills selected.</p>");
        }

        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}