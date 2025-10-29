package ui;

import java.awt.*;
import java.awt.event.*;
import dao.UserDAO;
import models.User;

public class RegisterForm extends Frame implements ActionListener {

    Label lblName, lblEmail, lblPassword, lblMessage;
    TextField txtName, txtEmail, txtPassword;
    Button btnRegister, btnBack;

    public RegisterForm() {
        setTitle("GVEI Registration Form");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setLocationRelativeTo(null); // center on screen

        // Labels
        lblName = new Label("Name:");
        lblEmail = new Label("Email:");
        lblPassword = new Label("Password:");
        lblMessage = new Label("");

        // Text fields
        txtName = new TextField();
        txtEmail = new TextField();
        txtPassword = new TextField();
        txtPassword.setEchoChar('*');

        // Buttons
        btnRegister = new Button("Register");
        btnBack = new Button("Back");

        // Add components
        add(lblName); add(txtName);
        add(lblEmail); add(txtEmail);
        add(lblPassword); add(txtPassword);
        add(btnRegister); add(btnBack);
        add(new Label()); add(lblMessage);

        // Listeners
        btnRegister.addActionListener(this);
        btnBack.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegister) {
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("All fields are required!");
                return;
            }

            User user = new User(0, name, email, password, "user"); // default role = user
            UserDAO dao = new UserDAO();
            if (dao.register(user)) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Registration successful!");
            } else {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("Registration failed! Email might exist.");
            }

        } else if (e.getSource() == btnBack) {
            dispose();
            new LoginForm(); // go back to login
        }
    }

    // Optional main method for testing
    public static void main(String[] args) {
        new RegisterForm();
    }
}
