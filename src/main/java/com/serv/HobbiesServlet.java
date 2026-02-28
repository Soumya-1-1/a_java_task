package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/HobbiesServlet")
public class HobbiesServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // getParameterValues() returns String array for checkboxes with same name
        String[] hobbies = request.getParameterValues("hobby");

        out.println("<html><body>");
        out.println("<h2>Your Selected Hobbies</h2>");

        if (hobbies != null && hobbies.length > 0) {
            out.println("<ul>");
            for (String hobby : hobbies) {
                out.println("<li>" + hobby + "</li>");
            }
            out.println("</ul>");
            out.println("<p>Total hobbies selected: <b>" + hobbies.length + "</b></p>");
        } else {
            out.println("<p style='color:red;'>No hobbies were selected.</p>");
        }

        out.println("<a href='hobbies.html'>Go Back</a>");
        out.println("</body></html>");
    }
}