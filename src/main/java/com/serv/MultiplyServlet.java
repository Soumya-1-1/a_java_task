package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/MultiplyServlet")
public class MultiplyServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int num1   = Integer.parseInt(request.getParameter("num1"));
        int num2   = Integer.parseInt(request.getParameter("num2"));
        int result = num1 * num2;

        out.println("<html><body>");
        out.println("<h2>Multiplication Result</h2>");
        out.println("<p>" + num1 + " &times; " + num2 + " = <b>" + result + "</b></p>");
        out.println("<a href='multiply.html'>Go Back</a>");
        out.println("</body></html>");
    }
}