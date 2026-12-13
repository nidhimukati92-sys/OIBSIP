package com.trainreservation.dao;

import com.trainreservation.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Date;
import java.security.SecureRandom;
public class ReservationDAO {
    private String generatePNR(Connection con) throws Exception {

    SecureRandom random = new SecureRandom();
    String sql = "SELECT pnr FROM bookings WHERE pnr = ?";

    while (true) {
        StringBuilder pnr = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            pnr.append(random.nextInt(10));
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pnr.toString());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return pnr.toString();
                }
            }
        }
    }
}

    // Book Ticket and Update Available Seats
    public int bookTicket(int userId, int trainId,
                          int seats, double fare, Date journeyDate) {

        String checkSql = "SELECT available_seats FROM trains WHERE train_id = ? FOR UPDATE";

        String updateSql = "UPDATE trains SET available_seats = available_seats - ? "
                + "WHERE train_id = ? AND available_seats >= ?";

        String insertSql = "INSERT INTO bookings "
                + "(user_id, train_id, number_of_seats, total_fare, journey_date, pnr, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, 'confirmed')";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int availableSeats;

                try (PreparedStatement ps = con.prepareStatement(checkSql)) {
                    ps.setInt(1, trainId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return -1;
                        }
                        availableSeats = rs.getInt("available_seats");
                    }
                }

                if (seats <= 0 || seats > availableSeats) {
                    con.rollback();
                    return -1;
                }

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setInt(1, seats);
                    ps.setInt(2, trainId);
                    ps.setInt(3, seats);

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return -1;
                    }
                }

                int bookingId = -1;

                try (PreparedStatement ps = con.prepareStatement(
                        insertSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, userId);
                    ps.setInt(2, trainId);
                    ps.setInt(3, seats);
                    ps.setDouble(4, fare);
                    ps.setDate(5, journeyDate);
                    String pnr=generatePNR(con);
                    ps.setString(6,pnr);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) {
                            bookingId = rs.getInt(1);
                        }
                    }
                }

                if (bookingId == -1) {
                    con.rollback();
                    return -1;
                }

                con.commit();
                return bookingId;

            } catch (Exception e) {
                con.rollback();
                throw e;
            }

        } catch (Exception e) {
            System.out.println("Booking Error: " + e.getMessage());
        }

        return -1;
    }

    // Get PNR using Booking ID
    public String getPNRByBookingId(int bookingId) {

        String sql = "SELECT pnr FROM bookings WHERE booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookingId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("pnr");
                }
            }

        } catch (Exception e) {
            System.out.println("PNR Fetch Error: " + e.getMessage());
        }

        return null;
    }
    // Search Booking Details
public ResultSet getBookingDetails(String pnr,int userId) {

    String sql = "SELECT b.booking_id, b.pnr, b.user_id, b.train_id, "
            + "b.number_of_seats, b.total_fare, b.journey_date, "
            + "b.booking_date, b.status, "
            + "p.name, p.age, p.gender, p.seat_number, "
            + "t.train_name, t.train_number, "
            + "t.source, t.destination "
            + "FROM bookings b "
            + "LEFT JOIN passengers p ON b.booking_id = p.booking_id "
            + "LEFT JOIN trains t ON b.train_id = t.train_id "
            + "WHERE b.pnr = ? AND b.user_id =?";

    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1,pnr);
        ps.setInt(2,userId);
        return ps.executeQuery();

    } catch (Exception e) {
        System.out.println("Search Error: " + e.getMessage());
    }

    return null;
}
     

    // Cancel Ticket and Restore Available Seats
    public boolean cancelTicket(int bookingId,int userId) {

        String selectSql = "SELECT train_id, number_of_seats FROM bookings "
                + "WHERE booking_id = ? AND user_id = ? AND status = 'confirmed' FOR UPDATE";

        String cancelSql = "UPDATE bookings SET status = 'cancelled' "
                + "WHERE booking_id = ? AND user_id = ? AND status = 'confirmed'";

        String restoreSql = "UPDATE trains SET available_seats = "
                + "LEAST(total_seats, available_seats + ?) WHERE train_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int trainId;
                int seats;

                try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                    ps.setInt(1, bookingId);
                    ps.setInt(2, userId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        trainId = rs.getInt("train_id");
                        seats = rs.getInt("number_of_seats");
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(cancelSql)) {
                    ps.setInt(1, bookingId);
                    ps.setInt(2,userId);

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(restoreSql)) {
                    ps.setInt(1, seats);
                    ps.setInt(2, trainId);
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (Exception e) {
                con.rollback();
                throw e;
            }

        } catch (Exception e) {
            System.out.println("Cancellation Error: " + e.getMessage());
        }

        return false;
    }
    // Get Booking History for a Customer
    public ResultSet getBookingHistory(int userId) {

        String sql = "SELECT b.booking_id, b.pnr,b.user_id, "
                + "t.train_name, t.train_number, "
                + "t.source, t.destination, "
                + "b.journey_date, b.number_of_seats, "
                + "b.total_fare, b.status, b.booking_date "
                + "FROM bookings b "
                + "LEFT JOIN trains t ON b.train_id = t.train_id "
                + "WHERE b.user_id = ? "
                + "ORDER BY b.booking_date DESC";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            return ps.executeQuery();

        } catch (Exception e) {
            System.out.println("Booking History Error: " + e.getMessage());
        }

        return null;
    }
}