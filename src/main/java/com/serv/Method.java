package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/Method")
public class Method extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getMethod();   // Returns "GET"

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>HTTP Method Information</h2>");
        out.println("<p>The HTTP method used for this request is: <b>" + method + "</b></p>");
        out.println("<p>request.getMethod() returned: <code>" + method + "</code></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }

    // Also handle POST to show contrast (if submitted via POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getMethod();   // Returns "POST"

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>HTTP Method Information</h2>");
        out.println("<p>The HTTP method used for this request is: <b>" + method + "</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}