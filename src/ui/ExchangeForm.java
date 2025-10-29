package ui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import dao.ExchangeOfferDAO;
import dao.VehicleDAO;
import models.ExchangeOffer;
import models.User;
import models.Vehicle;

public class ExchangeForm extends Frame implements ActionListener {

    Label lblVehicle, lblMessage;
    Choice choiceVehicle;
    Button btnApply, btnBack;
    User currentUser;

    public ExchangeForm(User user) {
        this.currentUser = user;

        setTitle("Exchange Vehicle Form");
        setSize(450, 250);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        lblVehicle = new Label("Select Your Vehicle:");
        lblMessage = new Label("");
        lblMessage.setForeground(Color.RED);

        choiceVehicle = new Choice();
        VehicleDAO vehicleDAO = new VehicleDAO();
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();

        boolean hasVehicles = false;
        for (Vehicle v : vehicles) {
            if (v.getOwnerId() == currentUser.getUserId()) {
                choiceVehicle.add(v.getPlateNo() + " (" + v.getFuelType() + ")");
                hasVehicles = true;
            }
        }

        if (!hasVehicles) {
            lblMessage.setText("You have no registered vehicles.");
        }

        btnApply = new Button("Apply for Exchange");
        btnBack = new Button("Back");

        add(lblVehicle);
        add(choiceVehicle);
        add(btnApply);
        add(btnBack);
        add(new Label());
        add(lblMessage);

        btnApply.addActionListener(this);
        btnBack.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnApply) {
            lblMessage.setForeground(Color.RED); // default to red

            String selected = choiceVehicle.getSelectedItem();
            if (selected == null || selected.isEmpty()) {
                lblMessage.setText("No vehicle selected.");
                return;
            }

            // Extract plate number
            String plate = selected.split(" ")[0];

            VehicleDAO vehicleDAO = new VehicleDAO();
            Vehicle vehicle = vehicleDAO.getVehicleByPlate(plate);

            if (vehicle == null) {
                lblMessage.setText("Vehicle not found!");
                return;
            }

            if (!vehicleDAO.isEligible(vehicle)) {
                lblMessage.setText("Vehicle not eligible for exchange.");
                return;
            }

            ExchangeOfferDAO offerDAO = new ExchangeOfferDAO();
            ExchangeOffer offer = offerDAO.createOffer(vehicle);

            if (offer != null) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Exchange offer created! Value: " + offer.getExchangeValue());
            } else {
                lblMessage.setText("Failed to create exchange offer.");
            }

        } else if (e.getSource() == btnBack) {
            dispose();
            new UserDashboard(currentUser); // Go back to dashboard
        }
    }

    // Optional main for standalone testing
    public static void main(String[] args) {
        // Test user with ID 1
        User testUser = new User(1, "Test User", "test@test.com", "pass", "user");
        new ExchangeForm(testUser);
    }
}
