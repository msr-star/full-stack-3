package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// NOTICE: These imports now start with 'jakarta', not 'javax'
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h2>Student List from Database (Tomcat 10)</h2>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Dept</th></tr>");
        
        try {
            Connection con = StudentDAO.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("sid") + "</td>");
                out.println("<td>" + rs.getString("sname") + "</td>");
                out.println("<td>" + rs.getString("sdept") + "</td>");
                out.println("</tr>");
            }
            con.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        out.println("</table>");
        out.println("</body></html>");
    }
}