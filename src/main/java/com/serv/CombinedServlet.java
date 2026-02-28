package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/CombinedServlet")
public class CombinedServlet extends HttpServlet {

    // doGet() calls the shared processRequest() method
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    // doPost() also calls the same shared processRequest() method
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    // Common method used by both doGet() and doPost()
    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String method = request.getMethod(); // Returns "GET" or "POST"
        String name   = request.getParameter("name"); // null for GET

        out.println("<html><body>");
        out.println("<h2>Combined Servlet Response</h2>");
        out.println("<p><b>Request Method:</b> " + method + "</p>");

        if (method.equals("POST") && name != null && !name.trim().isEmpty()) {
            out.println("<p><b>Hello,</b> " + name + "! This was a POST request.</p>");
        } else if (method.equals("GET")) {
            out.println("<p>This was a GET request. No form data was sent.</p>");
        }

        out.println("<br/><a href='combined.html'>Go Back</a>");
        out.println("</body></html>");
    }
}
