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

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sql = "SELECT id, student_name, category, description, status, complaint_date "
                   + "FROM complaints ORDER BY complaint_date DESC";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Admin Dashboard</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");
            out.println("<div class='login-card'>");

            out.println("<div class='icon'>👨‍💼</div>");
            out.println("<h1>Admin Dashboard</h1>");
            out.println("<p class='subtitle'>Complaint Management</p>");

            while (result.next()) {

                int id = result.getInt("id");

                out.println("<div>");
                out.println("<h3>Complaint #" + id + "</h3>");

                out.println("<p><b>Student:</b> "
                        + result.getString("student_name") + "</p>");

                out.println("<p><b>Category:</b> "
                        + result.getString("category") + "</p>");

                out.println("<p><b>Description:</b> "
                        + result.getString("description") + "</p>");

                out.println("<p><b>Current Status:</b> "
                        + result.getString("status") + "</p>");

                out.println("<form action='admin' method='post'>");

                out.println("<input type='hidden' name='id' value='"
                        + id + "'>");

                out.println("<label>Update Status:</label>");

                out.println("<select name='status'>");
                out.println("<option value='Pending'>Pending</option>");
                out.println("<option value='In Progress'>In Progress</option>");
                out.println("<option value='Resolved'>Resolved</option>");
                out.println("</select>");

                out.println("<button type='submit'>Update Status</button>");

                out.println("</form>");

                out.println("<p><b>Date:</b> "
                        + result.getTimestamp("complaint_date") + "</p>");

                out.println("<hr>");
                out.println("</div>");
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

            out.println("<h2>Admin Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String status = request.getParameter("status");

        String sql = "UPDATE complaints SET status = ? WHERE id = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, status);
            statement.setInt(2, Integer.parseInt(id));

            statement.executeUpdate();

            statement.close();
            connection.close();

            response.sendRedirect("admin");

        } catch (Exception e) {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<h2>Status Update Failed!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}