package com.trainreservation.dao;

import com.trainreservation.db.DBConnection;
import com.trainreservation.model.Train;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDAO {

    // Add Train
    public boolean addTrain(Train train) {

    String sql = "INSERT INTO trains "
            + "(train_number, train_name, source, destination, "
            + "departure_time, arrival_time, total_seats, available_seats, fare_per_seat) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, train.getTrainNumber());
        ps.setString(2, train.getTrainName());
        ps.setString(3, train.getSource());
        ps.setString(4, train.getDestination());
        ps.setString(5, train.getDepartureTime());
        ps.setString(6, train.getArrivalTime());
        ps.setInt(7, train.getTotalSeats());
        ps.setInt(8, train.getAvailableSeats());
        ps.setDouble(9, train.getFarePerSeat());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("Add Train Error: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}

    // View All Trains
    public List<Train> getAllTrains() {

        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Train train = new Train();

                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setSource(rs.getString("source"));
                train.setDestination(rs.getString("destination"));
                train.setDepartureTime(rs.getString("departure_time"));
                train.setArrivalTime(rs.getString("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFarePerSeat(rs.getDouble("fare_per_seat"));
                trains.add(train);
            }

        } catch (Exception e) {
            System.out.println("View Train Error: " + e.getMessage());
        }

        return trains;
    }

    // Update Train
    public boolean updateTrain(Train train) {

        String sql = "UPDATE trains SET train_number=?, train_name=?, "
                + "source=?, destination=?, departure_time=?, arrival_time=?, "
                + "total_seats=?, available_seats=?,fare_per_seat=? WHERE train_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, train.getTrainNumber());
            ps.setString(2, train.getTrainName());
            ps.setString(3, train.getSource());
            ps.setString(4, train.getDestination());
            ps.setString(5, train.getDepartureTime());
            ps.setString(6, train.getArrivalTime());
            ps.setInt(7, train.getTotalSeats());
            ps.setInt(8, train.getAvailableSeats());
            ps.setDouble(9, train.getFarePerSeat());
            ps.setInt(10, train.getTrainId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update Train Error: " + e.getMessage());
            return false;
        }
    }

    // Delete Train
    public boolean deleteTrain(int trainId) {

        String sql = "DELETE FROM trains WHERE train_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, trainId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete Train Error: " + e.getMessage());
            return false;
        }
    }
    // Search Trains by Source and Destination
public List<Train> searchTrains(String source, String destination) {

    List<Train> trains = new ArrayList<>();

    String sql = "SELECT * FROM trains "
            + "WHERE LOWER(source) = LOWER(?) "
            + "AND LOWER(destination) = LOWER(?) "
            + "AND available_seats > 0";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, source.trim());
        ps.setString(2, destination.trim());

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Train train = new Train();

                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setSource(rs.getString("source"));
                train.setDestination(rs.getString("destination"));
                train.setDepartureTime(rs.getString("departure_time"));
                train.setArrivalTime(rs.getString("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFarePerSeat(rs.getDouble("fare_per_seat"));

                trains.add(train);
            }
        }

    } catch (Exception e) {
        System.out.println("Search Train Error: " + e.getMessage());
    }

    return trains;
}
}
