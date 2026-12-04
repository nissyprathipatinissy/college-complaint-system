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

@WebServlet("/mycomplaints")
public class MyComplaintsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String studentName = request.getParameter("studentName");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sql = "SELECT id, category, description, status, complaint_date " +
                     "FROM complaints WHERE student_name = ? " +
                     "ORDER BY complaint_date DESC";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentName);

            ResultSet result = statement.executeQuery();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>My Complaints</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");
            out.println("<div class='login-card'>");

            out.println("<div class='icon'>📋</div>");
            out.println("<h1>My Complaints</h1>");
            out.println("<p class='subtitle'>Complaint History</p>");

            boolean found = false;

            while (result.next()) {
                found = true;

                out.println("<div>");
                out.println("<h3>Complaint #" + result.getInt("id") + "</h3>");
                out.println("<p><b>Category:</b> "
                        + result.getString("category") + "</p>");
                out.println("<p><b>Description:</b> "
                        + result.getString("description") + "</p>");
                out.println("<p><b>Status:</b> "
                        + result.getString("status") + "</p>");
                out.println("<p><b>Date:</b> "
                        + result.getTimestamp("complaint_date") + "</p>");
                out.println("<hr>");
                out.println("</div>");
            }

            if (!found) {
                out.println("<p>No complaints found for " + studentName + ".</p>");
            }

            out.println("<p>");
            out.println("<a href='dashboard.html'>← Back to Dashboard</a>");
            out.println("</p>");

            out.println("</div>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

            result.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            out.println("<h2>Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}