package ui;

import java.awt.*;
import models.User;

public class AdminDashboard extends Frame {

    public AdminDashboard(User user) {
        setTitle("Admin Dashboard - " + user.getName());
        setSize(600, 500);
        setLayout(new FlowLayout());

        Label lblWelcome = new Label("Welcome, Admin " + user.getName() + "! This is the admin dashboard.");
        add(lblWelcome);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }
}
