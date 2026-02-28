package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/GreaterNumservlet")
public class GreaterNumservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int num1 = Integer.parseInt(request.getParameter("num1"));
        int num2 = Integer.parseInt(request.getParameter("num2"));

        String result;
        if (num1 > num2)
            result = num1 + " is greater than " + num2;
        else if (num2 > num1)
            result = num2 + " is greater than " + num1;
        else
            result = "Both numbers are equal (" + num1 + ")";

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Result</h2>");
        out.println("<p><b>" + result + "</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}