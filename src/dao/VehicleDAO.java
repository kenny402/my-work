package dao;

import java.sql.*;
import java.util.*;
import models.Vehicle;
import utils.DBConnection;

public class VehicleDAO {

    public boolean registerVehicle(Vehicle v) {
        String sql = "INSERT INTO vehicles(owner_id, plate_no, vehicle_type, fuel_type, year, mileage) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, v.getOwnerId());
            stmt.setString(2, v.getPlateNo());
            stmt.setString(3, v.getVehicleType());
            stmt.setString(4, v.getFuelType());
            stmt.setInt(5, v.getYear());
            stmt.setDouble(6, v.getMileage());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isEligible(Vehicle v) {
        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - v.getYear();
        return age > 5 && (v.getFuelType().equalsIgnoreCase("Petrol") || v.getFuelType().equalsIgnoreCase("Diesel"));
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Vehicle(
                    rs.getInt("vehicle_id"),
                    rs.getInt("owner_id"),
                    rs.getString("plate_no"),
                    rs.getString("vehicle_type"),
                    rs.getString("fuel_type"),
                    rs.getInt("year"),
                    rs.getDouble("mileage")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Vehicle getVehicleByPlate(String plateNo) {
        String sql = "SELECT * FROM vehicles WHERE plate_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, plateNo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Vehicle(
                    rs.getInt("vehicle_id"),
                    rs.getInt("owner_id"),
                    rs.getString("plate_no"),
                    rs.getString("vehicle_type"),
                    rs.getString("fuel_type"),
                    rs.getInt("year"),
                    rs.getDouble("mileage")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
