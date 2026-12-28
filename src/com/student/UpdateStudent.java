package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {
    public static void main(String[] args) {

        String sql = "UPDATE students SET course = ? WHERE id = ?";

        try (Connection con = DBConnection.getConncetion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Spring Boot");
            ps.setInt(2, 2);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
