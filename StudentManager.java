package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentManager {

    // 1. UPDATED: Using the database 'students_db' you created in Workbench
    String url = "jdbc:mysql://localhost:3306/students_db";
    String un = "root";
    String pwd = "Guest99*"; // Check if this is your actual password!

    public String insertData(Student S) throws Exception {
        // Load Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Create Connection
        Connection con = DriverManager.getConnection(url, un, pwd);
        
        // SQL Query
        String qry = "insert into student values(?,?,?)";
        PreparedStatement ps = con.prepareStatement(qry);

        // 2. UPDATED: Using 'getSid' because your Student.java uses 'sid'
        ps.setInt(1, S.getSid());
        ps.setString(2, S.getSname());
        ps.setString(3, S.getSdept());

        // Execute
        ps.execute();

        con.close();

        return "Data has been inserted successfully";
    }
}