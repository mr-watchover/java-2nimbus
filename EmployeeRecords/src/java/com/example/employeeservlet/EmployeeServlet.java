/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.example.employeeservlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*; 
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/companydb";
    private static final String JDBC_USER = "root"; // or your MySQL user
    private static final String JDBC_PASS = "root123#";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empIdParam = request.getParameter("empid");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
            Statement stmt = conn.createStatement();

            out.println("<html><body style='font-family:Arial;'>");
            out.println("<h2>Employee Directory</h2>");
            out.println("<form method='get'>");
            out.println("Search Employee by ID: <input type='text' name='empid'/>");
            out.println("<input type='submit' value='Search'/>");
            out.println("</form><br>");

            String query;

            if (empIdParam != null && !empIdParam.isEmpty()) {
                query = "SELECT * FROM Employee WHERE EmpID = " + empIdParam;
            } else {
                query = "SELECT * FROM Employee";
            }

            ResultSet rs = stmt.executeQuery(query);

            out.println("<table border='1' cellpadding='5' cellspacing='0'>");
            out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");

            out.println("</body></html>");
            conn.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
