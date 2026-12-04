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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        String sql = "INSERT INTO students " +
                     "(name, student_id, password, email) " +
                     "VALUES (?, ?, ?, ?)";

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, studentId);
            statement.setString(3, password);
            statement.setString(4, email);

            statement.executeUpdate();

            out.println("<h2>Registration Successful!</h2>");
            out.println("<p>You can now login.</p>");

            statement.close();
            connection.close();

        } catch (Exception e) {

            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}