
package com.trainreservation.dao;

import com.trainreservation.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PassengerDAO {

    public boolean addPassenger(
            int bookingId,
            String name,
            String gender,
            int age) {

        String sql = "INSERT INTO passengers " +
                "(booking_id, name, gender, age) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, age);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(
                "Passenger Error: " + e.getMessage()
            );
            return false;
        }
    }
}