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

@WebServlet("/complaint")
public class ComplaintServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String studentName = request.getParameter("studentName");
        String category = request.getParameter("category");
        String description = request.getParameter("description");

        String sql = "INSERT INTO complaints " +
                     "(student_name, category, description) " +
                     "VALUES (?, ?, ?)";

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentName);
            statement.setString(2, category);
            statement.setString(3, description);

            statement.executeUpdate();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Complaint Submitted</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");
            out.println("<div class='login-card'>");

            out.println("<div class='icon'>✅</div>");
            out.println("<h1>Complaint Submitted Successfully!</h1>");
            out.println("<p>Your complaint has been saved.</p>");

            out.println("<p>");
            out.println("<a href='dashboard.html'>Back to Dashboard</a>");
            out.println("</p>");

            out.println("</div>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

            statement.close();
            connection.close();

        } catch (Exception e) {

            out.println("<h2>Complaint Submission Failed!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}