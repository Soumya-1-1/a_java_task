package com.serv;
import java.io.*;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/Temp")
public class Temp extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double celsius    = Double.parseDouble(request.getParameter("celsius"));
        double fahrenheit = (celsius * 9 / 5) + 32;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Temperature Conversion Result</h2>");
        out.println("<p>" + celsius + " °C = <b>" + fahrenheit + " °F</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}