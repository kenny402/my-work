package dao;

import java.sql.*;
import models.ExchangeOffer;
import models.Vehicle;
import utils.DBConnection;

public class ExchangeOfferDAO {

    // Accept a Vehicle object
    public ExchangeOffer createOffer(Vehicle vehicle) {
        ExchangeOffer offer = null;
        double baseValue = 10000; // Example base value
        double subsidy = 0.1;     // 10% subsidy
        double exchangeValue = baseValue + (vehicle.getYear() * 50); // simple formula
        double subsidyPercent = subsidy * 100;

        String sql = "INSERT INTO exchange_offers(vehicle_id, exchange_value, subsidy_percent, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, vehicle.getVehicleId());
            stmt.setDouble(2, exchangeValue);
            stmt.setDouble(3, subsidyPercent);
            stmt.setString(4, "Pending");

            int affected = stmt.executeUpdate();

            if (affected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    int offerId = rs.getInt(1);
                    offer = new ExchangeOffer(offerId, vehicle.getVehicleId(), exchangeValue, subsidyPercent, "Pending");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return offer;
    }
}
