package ui;

import java.awt.*;
import java.awt.event.*;
import dao.UserDAO;
import models.User;

public class LoginForm extends Frame implements ActionListener {

    Label lblEmail, lblPassword, lblMessage;
    TextField txtEmail, txtPassword;
    Button btnLogin, btnRegister;

    public LoginForm() {
        setTitle("GVEI Login");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2, 10, 10)); // 4 rows, 2 columns, 10px gaps
        setLocationRelativeTo(null); // center on screen

        // Labels
        lblEmail = new Label("Email:");
        lblPassword = new Label("Password:");
        lblMessage = new Label("");
        lblMessage.setForeground(Color.RED);

        // Text fields
        txtEmail = new TextField();
        txtPassword = new TextField();
        txtPassword.setEchoChar('*');

        // Buttons
        btnLogin = new Button("Login");
        btnRegister = new Button("Register");

        // Add components to frame
        add(lblEmail);
        add(txtEmail);
        add(lblPassword);
        add(txtPassword);
        add(btnLogin);
        add(btnRegister);
        add(new Label()); // empty placeholder
        add(lblMessage);  // message label

        // Add action listeners
        btnLogin.addActionListener(this);
        btnRegister.addActionListener(this);

        // Handle window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0); // closes app completely
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText().trim();

            if (email.isEmpty() || password.isEmpty()) {
                lblMessage.setText("Please enter email and password!");
                return;
            }

            UserDAO userDAO = new UserDAO();
            User user = userDAO.login(email, password);

            if (user != null) {
                lblMessage.setForeground(Color.GREEN);
                lblMessage.setText("Login successful! Welcome " + user.getName());
                dispose(); // close login form

                if (user.getRole().equalsIgnoreCase("admin")) {
                    new AdminDashboard(user); // open admin dashboard
                } else {
                    new UserDashboard(user);  // open user dashboard
                }

            } else {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("Invalid email or password!");
                txtPassword.setText(""); // clear password field
            }

        } else if (e.getSource() == btnRegister) {
            dispose();
            new RegisterForm(); // open registration form
        }
    }

    // For testing standalone
    public static void main(String[] args) {
        new LoginForm();
    }
}
