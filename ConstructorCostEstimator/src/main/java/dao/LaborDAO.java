package dao;

import java.sql.*;
import management.Labor;

public class LaborDAO {

    public void saveLabor(Labor labor) {
        String sql = "INSERT INTO labors (laborType, ratePerHour, hoursWorked, totalCost) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, labor.getLaborType());
            pstmt.setDouble(2, labor.getRatePerHour());
            pstmt.setInt(3, labor.getHoursWorked());
            pstmt.setDouble(4, labor.calculateLaborCost());

            pstmt.executeUpdate();
            System.out.println("✅ Labor Saved: " + labor.getLaborType());
        } catch (SQLException e) {
            System.out.println("❌ Error Saving Labor: " + e.getMessage());
        }
    }
}
