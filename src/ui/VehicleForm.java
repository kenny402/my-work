package ui;

import java.awt.*;
import java.awt.event.*;
import dao.VehicleDAO;
import models.Vehicle;
import models.User;

public class VehicleForm extends Frame implements ActionListener {

    Label lblPlate, lblType, lblFuel, lblYear, lblMileage, lblMessage;
    TextField txtPlate, txtYear, txtMileage;
    Choice choiceType, choiceFuel;
    Button btnRegister, btnBack;
    User currentUser;

    public VehicleForm(User user) {
        this.currentUser = user;
        setTitle("Vehicle Registration");
        setSize(400, 350);
        setLayout(new GridLayout(7, 2, 5, 5));
        setLocationRelativeTo(null);

        lblPlate = new Label("Plate Number:");
        lblType = new Label("Vehicle Type:");
        lblFuel = new Label("Fuel Type:");
        lblYear = new Label("Manufacture Year:");
        lblMileage = new Label("Mileage (km):");
        lblMessage = new Label("");

        txtPlate = new TextField();
        txtYear = new TextField();
        txtMileage = new TextField();

        choiceType = new Choice();
        choiceType.add("Car");
        choiceType.add("Bus");
        choiceType.add("Motorcycle");

        choiceFuel = new Choice();
        choiceFuel.add("Petrol");
        choiceFuel.add("Diesel");
        choiceFuel.add("Electric");

        btnRegister = new Button("Register Vehicle");
        btnBack = new Button("Back");

        add(lblPlate);
        add(txtPlate);
        add(lblType);
        add(choiceType);
        add(lblFuel);
        add(choiceFuel);
        add(lblYear);
        add(txtYear);
        add(lblMileage);
        add(txtMileage);
        add(btnRegister);
        add(btnBack);
        add(new Label());
        add(lblMessage);

        btnRegister.addActionListener(this);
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
        if (e.getSource() == btnRegister) {
            try {
                String plate = txtPlate.getText().trim();
                String type = choiceType.getSelectedItem();
                String fuel = choiceFuel.getSelectedItem();
                int year = Integer.parseInt(txtYear.getText().trim());
                double mileage = Double.parseDouble(txtMileage.getText().trim());

                Vehicle v = new Vehicle(0, currentUser.getUserId(), plate, type, fuel, year, mileage);

                VehicleDAO dao = new VehicleDAO();
                if (dao.registerVehicle(v)) {
                    lblMessage.setForeground(Color.GREEN);
                    lblMessage.setText("Vehicle registered successfully!");
                    if (dao.isEligible(v)) {
                        lblMessage.setText("Vehicle registered! Eligible for exchange.");
                    } else {
                        lblMessage.setText("Vehicle registered! Not eligible for exchange.");
                    }
                } else {
                    lblMessage.setForeground(Color.RED);
                    lblMessage.setText("Failed to register vehicle.");
                }

            } catch (Exception ex) {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("Invalid input! Please check values.");
            }

        } else if (e.getSource() == btnBack) {
            dispose();
            new UserDashboard(currentUser);
        }
    }
}
