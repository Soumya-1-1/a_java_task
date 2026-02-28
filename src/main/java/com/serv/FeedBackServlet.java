package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/FeedBackServlet")
public class FeedBackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name     = request.getParameter("name");
        String comments = request.getParameter("comments");

        out.println("<html><body>");
        out.println("<h2>Feedback Submitted!</h2>");
        out.println("<p>Thank you, <b>" + name + "</b>! We have received your feedback.</p>");
        out.println("<p><b>Your Comments:</b> " + comments + "</p>");
        out.println("<a href='feedback.html'>Submit Another</a>");
        out.println("</body></html>");
    }
}