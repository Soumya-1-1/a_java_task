package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RectangleServlet")
public class RectangleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double length = Double.parseDouble(request.getParameter("length"));
        double width  = Double.parseDouble(request.getParameter("width"));
        double area   = length * width;

        out.println("<html><body>");
        out.println("<h2>Rectangle Area Result</h2>");
        out.println("<p><b>Length :</b> " + length + "</p>");
        out.println("<p><b>Width  :</b> " + width  + "</p>");
        out.println("<p><b>Area   :</b> " + area   + " square units</p>");
        out.println("<a href='rectangle.html'>Go Back</a>");
        out.println("</body></html>");
    }
}