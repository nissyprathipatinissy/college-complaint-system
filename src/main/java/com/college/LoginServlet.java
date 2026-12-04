package com.college;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String studentId = request.getParameter("studentId");
        String password = request.getParameter("password");

        String sql = "SELECT * FROM students " +
                     "WHERE student_id = ? AND password = ?";

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentId);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                response.sendRedirect("dashboard.html");

            } else {

                out.println("<h2>Login Failed!</h2>");
                out.println("<p>Invalid Student ID or Password.</p>");
                out.println("<a href='index.html'>Try Again</a>");
            }

            result.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            out.println("<h2>Login Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}