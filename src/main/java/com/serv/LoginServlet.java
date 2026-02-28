package com.serv;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        out.println("<html><body>");
        out.println("<h2>Login Result</h2>");

        if (username.equals("admin") && password.equals("1234")) {
            out.println("<p style='color:green; font-size:18px;'>Login Successful! Welcome, " + username + "!</p>");
        } else {
            out.println("<p style='color:red; font-size:18px;'>Invalid Username or Password. Try again.</p>");
        }

        out.println("<a href='login.html'>Go Back</a>");
        out.println("</body></html>");
    }
}

