package com.library.dao;

import java.sql.*;

public class AdminDAO {

    public int getBorrowedBookCount() {
        int count = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "your_password");

            String sql = "SELECT COUNT(*) FROM borrowed_books";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}
