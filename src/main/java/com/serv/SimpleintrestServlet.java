package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/SimpleintrestServlet")
public class SimpleintrestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double principal = Double.parseDouble(request.getParameter("principal"));
        double rate      = Double.parseDouble(request.getParameter("rate"));
        double time      = Double.parseDouble(request.getParameter("time"));

        double si = (principal * rate * time) / 100;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Simple Interest Result</h2>");
        out.println("<p>Principal : " + principal + "</p>");
        out.println("<p>Rate      : " + rate + " %</p>");
        out.println("<p>Time      : " + time + " years</p>");
        out.println("<hr/>");
        out.println("<p><b>Simple Interest = (P × R × T) / 100 = " + si + "</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}