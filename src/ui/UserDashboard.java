package ui;

import java.awt.*;
import java.awt.event.*;
import models.User;

public class UserDashboard extends Frame {

    Label lblWelcome;
    Button btnRegisterVehicle, btnExchangeVehicle;
    User currentUser;

    public UserDashboard(User user) {
        this.currentUser = user;
        setTitle("User Dashboard - GVEI");
        setSize(500, 300);
        setLayout(new FlowLayout());

        // Welcome label
        lblWelcome = new Label("Welcome, " + user.getName());
        add(lblWelcome);

        // Buttons
        btnRegisterVehicle = new Button("Register Vehicle");
        btnExchangeVehicle = new Button("Apply for Exchange");
        add(btnRegisterVehicle);
        add(btnExchangeVehicle);

        // Button actions using anonymous inner classes
        btnRegisterVehicle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new VehicleForm(currentUser);
            }
        });

        btnExchangeVehicle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ExchangeForm(currentUser);
            }
        });

        // Window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Optional main method for testing
    public static void main(String[] args) {
        // Replace with a dummy user for testing
        User testUser = new User(1, "Test User", "test@example.com", "1234", "user");
        new UserDashboard(testUser);
    }
}
